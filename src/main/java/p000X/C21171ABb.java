package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.ABb, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21171ABb implements InterfaceC22101Afj {
    public final /* synthetic */ C9WU A00;

    public C21171ABb(C9WU c9wu) {
        this.A00 = c9wu;
    }

    @Override // p000X.InterfaceC22101Afj
    public void CXn(C9HF c9hf) {
        C143726nf c143726nf;
        C9WU c9wu = this.A00;
        AnonymousClass289 anonymousClass289 = C9WU.A0H;
        if (c9wu.A09 == EnumC28021Bz.A0c) {
            C74D c74d = new C74D();
            c74d.A01 = 10025;
            c74d.A02(c9hf.A06);
            c74d.A0B = c9hf.A00;
            c74d.A0Y = true;
            c74d.A0Z = true;
            c74d.A07 = c9wu.A0A;
            Parcelable.Creator creator = HeterogeneousMap.CREATOR;
            C35821gg c35821ggA00 = C35811gf.A00();
            AnonymousClass289 anonymousClass2892 = C9I8.A02;
            String str = c9hf.A02;
            String str2 = c9hf.A04;
            int iA04 = AbstractC93754aD.A04(str, str2, 1);
            C9I8 c9i8 = new C9I8();
            c9i8.A00 = str;
            c9i8.A01 = str2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c35821ggA00.A01(anonymousClass2892, c9i8);
            c74d.A01(c35821ggA00.A00());
            String str3 = c9hf.A01;
            if (str3 != null && !AbstractC18130li.A0Q(str3)) {
                c74d.A0S = str3;
            }
            String str4 = c9hf.A03;
            String str5 = c9hf.A05;
            if (str4 != null && !AbstractC18130li.A0Q(str4)) {
                c74d.A0E = 1L;
                c74d.A03(str4);
                c74d.A04(C6FS.A0X.actionName);
                c74d.A02 = 1;
            }
            if (str5 != null && !AbstractC18130li.A0Q(str5)) {
                c74d.A0F = 2L;
                c74d.A05(str5);
                c74d.A06(C6FS.A0X.actionName);
                c74d.A02 = iA04;
            }
            c143726nf = new C143726nf(AbstractC165627oS.A0o(c9wu.A02), new C142566lf(c74d));
        } else {
            c143726nf = null;
        }
        c9wu.A09(c143726nf);
    }

    @Override // p000X.InterfaceC22101Afj
    public void onError() {
        C9WU c9wu = this.A00;
        AnonymousClass289 anonymousClass289 = C9WU.A0H;
        c9wu.A09(null);
    }
}
