package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.52e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1072952e {
    @NeverInline
    public void A00(int i, String str, String str2) {
        C24750yX.A0G(str2, 2);
        A01(str, new RuntimeException(str2), i);
    }

    public void A01(String str, Throwable th, int i) {
        C24750yX.A0G(str, 1);
        InterfaceC09250Jq interfaceC09250JqACl = ((C0NX) AbstractC272018e.A05(66216)).ACl(str, i);
        interfaceC09250JqACl.CxF(th);
        interfaceC09250JqACl.report();
    }
}
