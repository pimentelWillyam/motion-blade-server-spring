package com.willyam.motionbladeserverspring.servant;

class AttackResult{
    DefenseMethod defenseMethod;
    AttackAttemptResult attackAttemptResult;

    AttackResult(AttackAttemptResult attackAttemptResult, DefenseMethod defenseMethod){
        this.defenseMethod = defenseMethod;
        this.attackAttemptResult = attackAttemptResult;
    }
}