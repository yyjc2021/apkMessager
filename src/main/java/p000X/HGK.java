package p000X;

import com.facebook.user.model.User;
import com.google.common.base.Platform;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.RegularImmutableSet;
import java.util.concurrent.Callable;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class HGK implements Callable {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C35318Gq0 A01;
    public final /* synthetic */ G65 A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;

    public HGK(C35318Gq0 c35318Gq0, G65 g65, String str, String str2, int i) {
        this.A01 = c35318Gq0;
        this.A03 = str;
        this.A04 = str2;
        this.A00 = i;
        this.A02 = g65;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        C35318Gq0 c35318Gq0;
        ImmutableList immutableListM410of;
        ImmutableList immutableListM410of2 = ImmutableList.m410of();
        try {
            c35318Gq0 = this.A01;
            String str = this.A03;
            String str2 = this.A04;
            String str3 = c35318Gq0.A06;
            String strTrim = str != null ? str.trim() : "";
            if (Platform.stringIsNullOrEmpty(strTrim)) {
                immutableListM410of2 = ImmutableList.m410of();
            } else {
                try {
                    GK7 gk7 = c35318Gq0.A03;
                    C32983Fgg c32983Fgg = c35318Gq0.A04;
                    int i = c32983Fgg.A00;
                    ImmutableList immutableList = c32983Fgg.A01;
                    RegularImmutableSet regularImmutableSet = RegularImmutableSet.A05;
                    C32814Fca c32814Fca = new C32814Fca();
                    c32814Fca.A06 = strTrim;
                    c32814Fca.A02 = gk7;
                    c32814Fca.A01 = i;
                    c32814Fca.A00 = 0;
                    c32814Fca.A08 = null;
                    c32814Fca.A03 = immutableList;
                    c32814Fca.A07 = "UNIVERSAL_ALL";
                    c32814Fca.A04 = regularImmutableSet;
                    c32814Fca.A05 = str2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    immutableListM410of = (ImmutableList) c35318Gq0.A02.A00(c32814Fca).get();
                } catch (Exception e) {
                    C18960nH.A0I(str3, "Exception during filtering", e);
                    immutableListM410of = ImmutableList.m410of();
                }
                ImmutableList.Builder builder = ImmutableList.builder();
                C4GG it = immutableListM410of.iterator();
                while (it.hasNext()) {
                    Object obj = ((G48) it.next()).A02;
                    if (obj != null && (!c35318Gq0.A04.A03 || !(obj instanceof User) || !((User) obj).A27)) {
                        builder.add(obj);
                    }
                }
                immutableListM410of2 = builder.build();
            }
            ((GDB) c35318Gq0.A01.get()).A01(this.A00);
        } catch (Exception e2) {
            c35318Gq0 = this.A01;
            ((GDB) c35318Gq0.A01.get()).A00(this.A00);
            C18960nH.A0H(c35318Gq0.A06, "Exception loading non contacts", e2);
        }
        c35318Gq0.A05.BzG(ECG.A0Z(immutableListM410of2), c35318Gq0, this.A02, this.A03);
        return null;
    }
}
