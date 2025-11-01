package p000X;

import android.content.Context;

/* renamed from: X.DHj, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27987DHj implements C48Y {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ C27851D9w A01;
    public final /* synthetic */ Integer A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;

    public C27987DHj(Context context, C27851D9w c27851D9w, Integer num, String str, String str2, String str3) {
        this.A01 = c27851D9w;
        this.A05 = str;
        this.A04 = str2;
        this.A03 = str3;
        this.A02 = num;
        this.A00 = context;
    }

    @Override // p000X.C48Y
    public /* bridge */ /* synthetic */ void Ct4(Object obj) {
        C27851D9w c27851D9w;
        String str;
        String str2;
        String str3;
        Integer num;
        Context context;
        String str4;
        AbstractC11950Wl abstractC11950Wl = (AbstractC11950Wl) obj;
        if (abstractC11950Wl != null) {
            if (abstractC11950Wl instanceof C0V9) {
                str4 = new String(((C0V9) abstractC11950Wl).A00, AnonymousClass062.A05);
                c27851D9w = this.A01;
                str = this.A05;
                str2 = this.A04;
                str3 = this.A03;
                num = this.A02;
                context = this.A00;
            } else {
                if (!(abstractC11950Wl instanceof C11700Vi)) {
                    throw C18N.A16();
                }
                c27851D9w = this.A01;
                str = this.A05;
                str2 = this.A04;
                str3 = this.A03;
                num = this.A02;
                context = this.A00;
                str4 = "";
            }
            C27851D9w.A01(context, c27851D9w, num, str, str2, str3, str4);
        }
    }
}
