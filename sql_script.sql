-- MySQL Workbench Forward Engineering

SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0;
SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0;
SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION';

-- -----------------------------------------------------
-- Schema mydb
-- -----------------------------------------------------
-- -----------------------------------------------------
-- Schema employee_directory
-- -----------------------------------------------------
-- -----------------------------------------------------
-- Schema fintrack
-- -----------------------------------------------------

-- -----------------------------------------------------
-- Schema fintrack
-- -----------------------------------------------------
CREATE SCHEMA IF NOT EXISTS `fintrack` DEFAULT CHARACTER SET latin1 ;
USE `fintrack` ;

-- -----------------------------------------------------
-- Table `fintrack`.`category`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `fintrack`.`category` (
  `id` INT(11) NOT NULL,
  `name` VARCHAR(255) NULL DEFAULT NULL,
  PRIMARY KEY (`id`))
ENGINE = InnoDB
DEFAULT CHARACTER SET = latin1;


-- -----------------------------------------------------
-- Table `fintrack`.`client`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `fintrack`.`client` (
  `id` INT(11) NOT NULL AUTO_INCREMENT,
  `email` VARCHAR(255) NULL DEFAULT NULL,
  `first_name` VARCHAR(255) NULL DEFAULT NULL,
  `last_name` VARCHAR(255) NULL DEFAULT NULL,
  PRIMARY KEY (`id`))
ENGINE = InnoDB
AUTO_INCREMENT = 9
DEFAULT CHARACTER SET = latin1;


-- -----------------------------------------------------
-- Table `fintrack`.`expense`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `fintrack`.`expense` (
  `id` INT(11) NOT NULL AUTO_INCREMENT,
  `amount` INT(11) NULL DEFAULT NULL,
  `date_time` VARCHAR(255) NULL DEFAULT NULL,
  `description` VARCHAR(400) NULL DEFAULT NULL,
  `category_id` INT(11) NULL DEFAULT NULL,
  `client_id` INT(11) NULL DEFAULT NULL,
  PRIMARY KEY (`id`),
  INDEX `FKmvjm59reb5i075vu38bwcaqj6` (`category_id` ASC) VISIBLE,
  INDEX `FKq0le09a1upxs1ctbr5mpoltep` (`client_id` ASC) VISIBLE,
  CONSTRAINT `FKmvjm59reb5i075vu38bwcaqj6`
    FOREIGN KEY (`category_id`)
    REFERENCES `fintrack`.`category` (`id`),
  CONSTRAINT `FKq0le09a1upxs1ctbr5mpoltep`
    FOREIGN KEY (`client_id`)
    REFERENCES `fintrack`.`client` (`id`))
ENGINE = InnoDB
AUTO_INCREMENT = 16
DEFAULT CHARACTER SET = latin1;


-- -----------------------------------------------------
-- Table `fintrack`.`role`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `fintrack`.`role` (
  `id` INT(11) NOT NULL,
  `name` VARCHAR(255) NULL DEFAULT NULL,
  PRIMARY KEY (`id`))
ENGINE = InnoDB
DEFAULT CHARACTER SET = latin1;


-- -----------------------------------------------------
-- Table `fintrack`.`user`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `fintrack`.`user` (
  `id` INT(11) NOT NULL AUTO_INCREMENT,
  `password` VARCHAR(255) NULL DEFAULT NULL,
  `user_name` VARCHAR(255) NULL DEFAULT NULL,
  `client_id` INT(11) NULL DEFAULT NULL,
  `enabled` BIT(1) NULL DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE INDEX `UK_rb7eox526ilbewv2wuv5bnsrt` (`client_id` ASC) VISIBLE,
  CONSTRAINT `FKrl8au09hfjd9742b89li2rb3`
    FOREIGN KEY (`client_id`)
    REFERENCES `fintrack`.`client` (`id`))
ENGINE = InnoDB
AUTO_INCREMENT = 9
DEFAULT CHARACTER SET = latin1;


-- -----------------------------------------------------
-- Table `fintrack`.`users_roles`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `fintrack`.`users_roles` (
  `user_id` INT(11) NOT NULL,
  `role_id` INT(11) NOT NULL,
  INDEX `FKt4v0rrweyk393bdgt107vdx0x` (`role_id` ASC) VISIBLE,
  INDEX `FKgd3iendaoyh04b95ykqise6qh` (`user_id` ASC) VISIBLE,
  CONSTRAINT `FKgd3iendaoyh04b95ykqise6qh`
    FOREIGN KEY (`user_id`)
    REFERENCES `fintrack`.`user` (`id`),
  CONSTRAINT `FKt4v0rrweyk393bdgt107vdx0x`
    FOREIGN KEY (`role_id`)
    REFERENCES `fintrack`.`role` (`id`))
ENGINE = InnoDB
DEFAULT CHARACTER SET = latin1;


SET SQL_MODE=@OLD_SQL_MODE;
SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS;
SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS;
