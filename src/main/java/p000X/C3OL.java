package p000X;

import java.util.concurrent.ScheduledExecutorService;

/* renamed from: X.3OL, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3OL implements C48Y {

    /* renamed from: $t */
    public final int f306$t;
    public final Object A00;

    public C3OL(Object obj, int i) {
        this.f306$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    @Override // p000X.C48Y
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void Ct4(Object obj) {
        String strA0Z;
        C22I c22i;
        String str;
        Object objA0e;
        switch (this.f306$t) {
            case 0:
                String str2 = (String) obj;
                c22i = (C22I) this.A00;
                if (str2 == null) {
                    c22i.A03();
                    return;
                }
                ScheduledExecutorService scheduledExecutorService = AbstractC99344kW.A01;
                boolean zA0V = AbstractC18130li.A0V(str2, "?", false);
                StringBuilder sbA0k = AnonymousClass001.A0k();
                if (zA0V) {
                    sbA0k.append(str2);
                    str = "&_nc_zrf=1";
                } else {
                    sbA0k.append(str2);
                    str = "?_nc_zrf=1";
                }
                objA0e = AnonymousClass001.A0e(str, sbA0k);
                break;
            case 1:
                CP8 cp8 = (CP8) obj;
                if (!(cp8 instanceof C93844aN)) {
                    if (cp8 instanceof C23227AzL) {
                        strA0Z = AnonymousClass001.A0Z(cp8, "Failed to fetch auto EB upsell type: ", AnonymousClass001.A0k());
                    } else if (cp8 != null) {
                        return;
                    } else {
                        strA0Z = "Received null result for auto EB upsell type";
                    }
                    C18960nH.A0E("AutoEbUpsellTypeFetchJob", strA0Z);
                    return;
                }
                MHK mhk = (MHK) ((C93844aN) cp8).A00;
                C22F c22f = (C22F) C273418w.A0D((C273418w) this.A00);
                String strName = mhk.name();
                C24750yX.A0G(strName, 0);
                C48c c48cA02 = C22F.A02(c22f);
                c48cA02.CkF(AbstractC462821t.A00(c22f, C1DM.A6G), strName);
                c48cA02.commitImmediately();
                return;
            default:
                CP8 cp82 = (CP8) obj;
                c22i = (C22I) this.A00;
                if (cp82 instanceof C93844aN) {
                    boolean z = ((CharSequence) ((C93844aN) cp82).A00).length() > 0;
                    objA0e = Boolean.valueOf(z);
                    break;
                }
        }
        c22i.A05(objA0e);
    }
}
