package p000X;

import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.0dk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C14530dk extends AbstractC15710fm {
    public static final InterfaceC16100gU A00 = new C16070gR("android.intent.action.VIEW", 268435456, null);

    public C14530dk() {
        C25070zm c25070zmA06 = C09a.A00().A06();
        Set set = AbstractC14510di.A00;
        Integer num = C0RG.A00;
        C14270dK c14270dK = new C14270dK();
        c14270dK.A00 = num;
        c14270dK.A01 = set;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        super(c25070zmA06, new C15470fK().A00(), A00, c14270dK);
    }
}
