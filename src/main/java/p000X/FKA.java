package p000X;

import java.util.Arrays;
import java.util.List;

/* JADX WARN: $VALUES field not found */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes7.dex */
public final class FKA {
    public static final FKA A00;
    public static final FKA A01;
    public final String name;
    public final List steps;

    static {
        EnumC32442FKj enumC32442FKj = EnumC32442FKj.RequestReceived;
        EnumC32442FKj enumC32442FKj2 = EnumC32442FKj.RequestInitiated;
        EnumC32442FKj enumC32442FKj3 = EnumC32442FKj.ActionIdSet;
        EnumC32442FKj enumC32442FKj4 = EnumC32442FKj.ActionCompleted;
        A01 = new FKA("StartCallRequest", "start_call", new EnumC32442FKj[]{enumC32442FKj, enumC32442FKj2, enumC32442FKj3, enumC32442FKj4}, 0);
        A00 = new FKA("SendMessageRequest", "send_message", new EnumC32442FKj[]{enumC32442FKj, enumC32442FKj2, enumC32442FKj3, enumC32442FKj4}, 1);
    }

    public FKA(String str, String str2, EnumC32442FKj[] enumC32442FKjArr, int i) {
        this.name = str2;
        this.steps = Arrays.asList(enumC32442FKjArr);
    }
}
