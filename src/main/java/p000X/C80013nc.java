package p000X;

import kotlin.jvm.functions.Function2;

/* renamed from: X.3nc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C80013nc extends C0RQ implements Function2 {
    public static final C80013nc A00 = new C80013nc();

    public C80013nc() {
        super(2);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        C24750yX.A0G(obj, 0);
        C24750yX.A0G(obj2, 1);
        if (!obj2.equals(C80043nf.A00)) {
            String str = obj2 instanceof AbstractC186988qx ? C8QV.A00((AbstractC186988qx) obj2).localCallId : null;
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("DISPATCH RECEIVED AFTER CALLSTATE == IDLE & CallUiFinished.");
            sbA0k.append(str != null ? AbstractC10760Rg.A0Z("\nlocalCallId: ", str) : "");
            sbA0k.append("\naction: ");
            sbA0k.append(obj2);
            sbA0k.append(' ');
            C78333kU.A02("RpStores", sbA0k.toString());
        }
        return obj;
    }
}
