package p000X;

import com.facebook.messaging.model.messages.ProfileRange;
import kotlin.jvm.functions.Function1;

/* renamed from: X.7fn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C160617fn extends C0RQ implements Function1 {
    public static final C160617fn A00 = new C160617fn();

    public C160617fn() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        ProfileRange profileRange = (ProfileRange) obj;
        if (C24750yX.areEqual(AbstractC133786Qd.A00(C0RG.A0u), profileRange.type)) {
            return AbstractC157317Zn.A01(C0RG.A1G);
        }
        String str = profileRange.type;
        C24750yX.A0F(str);
        return str;
    }
}
