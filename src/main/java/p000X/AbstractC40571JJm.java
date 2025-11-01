package p000X;

import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;

/* renamed from: X.JJm, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40571JJm {
    public static final Map A00;
    public static final Map A01;
    public static final Map A02;

    static {
        HashMap mapA0w = AnonymousClass001.A0w();
        A02 = mapA0w;
        Hashtable hashtable = new Hashtable();
        A01 = hashtable;
        Hashtable hashtable2 = new Hashtable();
        A00 = hashtable2;
        EnumC39839Ivk enumC39839Ivk = EnumC39839Ivk.FETCH_FEEDBACK;
        mapA0w.put(enumC39839Ivk, 2132023201);
        EnumC39839Ivk enumC39839Ivk2 = EnumC39839Ivk.SEND_REPORT;
        AnonymousClass001.A1E(enumC39839Ivk2, mapA0w, 2132023210);
        EnumC39839Ivk enumC39839Ivk3 = EnumC39839Ivk.FETCH_REPORT_CONFIRMATION_PROMPT;
        mapA0w.put(enumC39839Ivk3, 2132023201);
        EnumC39839Ivk enumC39839Ivk4 = EnumC39839Ivk.FETCH_FRX_NT_PROMPT;
        mapA0w.put(enumC39839Ivk4, 2132023201);
        EnumC39839Ivk enumC39839Ivk5 = EnumC39839Ivk.FEEDBACK;
        hashtable.put(enumC39839Ivk, enumC39839Ivk5);
        hashtable.put(enumC39839Ivk5, enumC39839Ivk2);
        EnumC39839Ivk enumC39839Ivk6 = EnumC39839Ivk.CONFIRMATION;
        hashtable.put(enumC39839Ivk2, enumC39839Ivk6);
        EnumC39839Ivk enumC39839Ivk7 = EnumC39839Ivk.DISMISSED;
        hashtable.put(enumC39839Ivk6, enumC39839Ivk7);
        EnumC39839Ivk enumC39839Ivk8 = EnumC39839Ivk.REPORT_CONFIRMATION_PROMPT;
        hashtable.put(enumC39839Ivk3, enumC39839Ivk8);
        hashtable.put(enumC39839Ivk8, enumC39839Ivk6);
        EnumC39839Ivk enumC39839Ivk9 = EnumC39839Ivk.FRX_NT_PROMPT;
        hashtable.put(enumC39839Ivk4, enumC39839Ivk9);
        hashtable.put(enumC39839Ivk9, enumC39839Ivk7);
        hashtable2.put(enumC39839Ivk, enumC39839Ivk7);
        hashtable2.put(enumC39839Ivk5, enumC39839Ivk7);
        hashtable2.put(enumC39839Ivk2, enumC39839Ivk5);
        hashtable2.put(enumC39839Ivk6, enumC39839Ivk7);
        hashtable2.put(enumC39839Ivk3, enumC39839Ivk6);
        hashtable2.put(enumC39839Ivk8, enumC39839Ivk7);
        hashtable2.put(enumC39839Ivk4, enumC39839Ivk6);
        hashtable2.put(enumC39839Ivk9, enumC39839Ivk6);
    }
}
