package p000X;

import androidx.lifecycle.MutableLiveData;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.Map;

/* renamed from: X.GpC, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35269GpC implements C4BO {
    public boolean A00;
    public boolean A01;
    public final /* synthetic */ F3B A02;

    public C35269GpC(F3B f3b) {
        this.A02 = f3b;
    }

    @Override // p000X.C4BO
    public String BKa() {
        return "LobbySharedViewModelImpl";
    }

    @Override // p000X.C4BO
    public void CFc(AbstractC186988qx abstractC186988qx) {
        C24750yX.A0G(abstractC186988qx, 0);
        CallModel callModelA01 = C8QN.A01(abstractC186988qx);
        boolean zA0G = C8R2.A0G(callModelA01);
        if (zA0G != this.A00) {
            this.A00 = zA0G;
            F3B f3b = this.A02;
            MutableLiveData mutableLiveData = f3b.A00;
            C31773Et8 c31773Et8A00 = F3B.A00(f3b);
            boolean z = c31773Et8A00.A0H;
            boolean z2 = c31773Et8A00.A0O;
            boolean z3 = c31773Et8A00.A0Q;
            boolean z4 = c31773Et8A00.A0T;
            int i = c31773Et8A00.A01;
            String str = c31773Et8A00.A0A;
            UserKey userKey = c31773Et8A00.A04;
            String str2 = c31773Et8A00.A08;
            ImmutableList immutableList = c31773Et8A00.A05;
            Map map = c31773Et8A00.A0G;
            int i2 = c31773Et8A00.A00;
            String str3 = c31773Et8A00.A09;
            String str4 = c31773Et8A00.A0C;
            String str5 = c31773Et8A00.A0B;
            boolean z5 = c31773Et8A00.A0P;
            int i3 = c31773Et8A00.A02;
            mutableLiveData.postValue(new C31773Et8(c31773Et8A00.A03, userKey, immutableList, c31773Et8A00.A06, c31773Et8A00.A07, str, str2, str3, str4, str5, c31773Et8A00.A0F, c31773Et8A00.A0D, c31773Et8A00.A0E, map, i, i2, i3, z, z2, z3, z4, z5, c31773Et8A00.A0R, c31773Et8A00.A0I, c31773Et8A00.A0N, c31773Et8A00.A0L, c31773Et8A00.A0M, zA0G, c31773Et8A00.A0J, c31773Et8A00.A0S));
        }
        boolean z6 = !C8R2.A0F(callModelA01);
        if (z6 != this.A01) {
            this.A01 = z6;
            F3B f3b2 = this.A02;
            MutableLiveData mutableLiveData2 = f3b2.A00;
            C31773Et8 c31773Et8A002 = F3B.A00(f3b2);
            boolean z7 = c31773Et8A002.A0H;
            boolean z8 = c31773Et8A002.A0O;
            boolean z9 = c31773Et8A002.A0T;
            int i4 = c31773Et8A002.A01;
            String str6 = c31773Et8A002.A0A;
            UserKey userKey2 = c31773Et8A002.A04;
            String str7 = c31773Et8A002.A08;
            ImmutableList immutableList2 = c31773Et8A002.A05;
            Map map2 = c31773Et8A002.A0G;
            int i5 = c31773Et8A002.A00;
            String str8 = c31773Et8A002.A09;
            String str9 = c31773Et8A002.A0C;
            String str10 = c31773Et8A002.A0B;
            boolean z10 = c31773Et8A002.A0P;
            int i6 = c31773Et8A002.A02;
            mutableLiveData2.postValue(new C31773Et8(c31773Et8A002.A03, userKey2, immutableList2, c31773Et8A002.A06, c31773Et8A002.A07, str6, str7, str8, str9, str10, c31773Et8A002.A0F, c31773Et8A002.A0D, c31773Et8A002.A0E, map2, i4, i5, i6, z7, z8, z6, z9, z10, c31773Et8A002.A0R, c31773Et8A002.A0I, c31773Et8A002.A0N, c31773Et8A002.A0L, c31773Et8A002.A0M, c31773Et8A002.A0K, c31773Et8A002.A0J, c31773Et8A002.A0S));
        }
    }
}
