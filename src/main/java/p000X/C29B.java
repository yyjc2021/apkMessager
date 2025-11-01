package p000X;

import android.os.Bundle;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.util.TriState;
import com.facebook.messaging.inbox.units.StaticUnitConfig;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadConnectivityData;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.google.common.base.Charsets;
import com.google.common.collect.ImmutableMap;

/* renamed from: X.29B */
/* loaded from: classes2.dex */
public final class C29B extends C48U {
    public final TriState A00;
    public final ThreadSummary A01;
    public final EnumC35341fo A02;
    public final InterfaceC78183kB A03;
    public final HeterogeneousMap A04;
    public final C33901cz A05;
    public final InterfaceC90074Ie A06;
    public final ImmutableMap A07;
    public final Integer A08;
    public final String A09;
    public final Bundle A0A;
    public final boolean A0B;
    public final boolean A0C;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29B(Bundle bundle, TriState triState, StaticUnitConfig staticUnitConfig, ThreadSummary threadSummary, EnumC35341fo enumC35341fo, InterfaceC78183kB interfaceC78183kB, HeterogeneousMap heterogeneousMap, C33901cz c33901cz, InterfaceC90074Ie interfaceC90074Ie, ImmutableMap immutableMap, Integer num, String str, boolean z, boolean z2) {
        super(null, staticUnitConfig);
        C24750yX.A0G(staticUnitConfig, 1);
        C24750yX.A0G(enumC35341fo, 3);
        C24750yX.A0G(heterogeneousMap, 15);
        this.A02 = enumC35341fo;
        this.A06 = interfaceC90074Ie;
        this.A08 = num;
        this.A00 = triState;
        this.A05 = c33901cz;
        this.A07 = immutableMap;
        this.A04 = heterogeneousMap;
        this.A01 = threadSummary;
        this.A03 = interfaceC78183kB;
        this.A09 = str;
        this.A0C = z;
        this.A0B = z2;
        this.A0A = bundle;
    }

    @Override // p000X.C48U, p000X.AbstractC877946x
    public long A00() {
        L78 l78A00 = AbstractC877946x.A02.A00();
        String str = ((C48U) this).A00.A03;
        C24750yX.A0C(str);
        l78A00.A01(str, Charsets.UTF_8);
        ThreadKey threadKey = this.A01.A0i;
        l78A00.A05((((((((((threadKey.A06.hashCode() * 63) + threadKey.A04) * 63) + threadKey.A02) * 63) + threadKey.A05) * 63) + threadKey.A03) * 63) + threadKey.A01);
        return l78A00.A03().A03();
    }

    @Override // p000X.C48U, p000X.AbstractC877946x
    public String A01() {
        ThreadSummary threadSummary = this.A01;
        ThreadKey threadKey = threadSummary.A0i;
        C24750yX.A0C(threadKey);
        Long lValueOf = threadKey.A04 != -1 ? Long.valueOf(threadKey.A0w()) : threadSummary.A1Y;
        StringBuilder sb = new StringBuilder();
        String str = ((C48U) this).A00.A03;
        C24750yX.A0C(str);
        sb.append(str);
        sb.append(':');
        sb.append(lValueOf);
        return sb.toString();
    }

    @Override // p000X.C48U, p000X.AbstractC877946x
    public void A02(C29I c29i) {
        EnumC51172Oe enumC51172OeBJY;
        super.A02(c29i);
        ImmutableMap.Builder builder = new ImmutableMap.Builder(4);
        ThreadSummary threadSummary = this.A01;
        builder.put("unr", String.valueOf(C2P5.A0H(threadSummary)));
        InterfaceC78183kB interfaceC78183kB = this.A03;
        if (interfaceC78183kB != null && (enumC51172OeBJY = interfaceC78183kB.BJY()) != null) {
            builder.put("bt", enumC51172OeBJY.toString());
        }
        Integer num = this.A08;
        if (num != C0RG.A00) {
            builder.put("pt", 1 - num.intValue() != 0 ? "NONE" : "WAVE");
        }
        String str = this.A09;
        if (str != null && str.length() != 0) {
            builder.put("ra", str);
        }
        ThreadConnectivityData threadConnectivityData = threadSummary.A0u;
        builder.put("cs", threadConnectivityData != null ? threadConnectivityData.A00() : XplatRemoteAsset.UNKNOWN);
        builder.put("sid", threadConnectivityData != null ? threadConnectivityData.A03 : ConstantsKt.CAMERA_ID_FRONT);
        EnumC28011By enumC28011By = threadSummary.A0c;
        builder.put("f", enumC28011By != null ? String.valueOf(enumC28011By) : C24750yX.A03(EnumC28011By.A0S));
        builder.put("tk", threadSummary.A0i.toString());
        Integer num2 = ((C48U) this).A00.A00;
        C24750yX.A0C(num2);
        int iIntValue = num2.intValue();
        int i = 0;
        switch (iIntValue) {
            case 1:
                i = 2;
                break;
            case 2:
                i = 8;
                break;
            case 3:
                i = 23;
                break;
            case 4:
                i = 24;
                break;
            case 5:
                i = 26;
                break;
            case 10:
                i = 62;
                break;
            case 12:
                i = 65;
                break;
            case 13:
                i = 66;
                break;
            case 14:
                i = 67;
                break;
        }
        builder.put("ut", String.valueOf(i));
        builder.putAll(this.A07);
        ImmutableMap immutableMapBuild = builder.build();
        C24750yX.A0C(immutableMapBuild);
        c29i.A03 = immutableMapBuild;
        c29i.A00 = this.A0A;
    }

    public final String A03() {
        EnumC52332Tp enumC52332Tp = this.A01.A0U;
        if (enumC52332Tp == null || enumC52332Tp == EnumC52332Tp.A0E) {
            return null;
        }
        return enumC52332Tp.toString();
    }

    @Override // p000X.InterfaceC877646s
    public C29L Auj() {
        return C29L.A1N;
    }

    @Override // p000X.InterfaceC877646s
    public String BO4() {
        return "THREAD";
    }

    @Override // p000X.InterfaceC877646s
    public boolean Baq(InterfaceC877646s interfaceC877646s) {
        C24750yX.A0G(interfaceC877646s, 0);
        if (!C24750yX.areEqual(interfaceC877646s.getClass(), C29B.class)) {
            return false;
        }
        C29B c29b = (C29B) interfaceC877646s;
        if (this.A0C != c29b.A0C || this.A0B != c29b.A0B || this.A00 != c29b.A00 || this.A08 != c29b.A08 || this.A02 != c29b.A02) {
            return false;
        }
        ThreadSummary threadSummary = this.A01;
        long j = threadSummary.A0O;
        ThreadSummary threadSummary2 = c29b.A01;
        if (j != threadSummary2.A0O || threadSummary.A02 != threadSummary2.A02 || !threadSummary.A0i.equals(threadSummary2.A0i) || threadSummary.A0N != threadSummary2.A0N || threadSummary.A2P != threadSummary2.A2P || threadSummary.A2U != threadSummary2.A2U || C2P5.A0H(threadSummary) != C2P5.A0H(threadSummary2) || threadSummary.A2B != threadSummary2.A2B || threadSummary.A2A != threadSummary2.A2A || threadSummary.A2G != threadSummary2.A2G || threadSummary.B3R() != threadSummary2.B3R() || !C24750yX.areEqual(threadSummary.A1B, threadSummary2.A1B) || !C24750yX.areEqual(threadSummary.A1s, threadSummary2.A1s) || threadSummary.A0c != threadSummary2.A0c || !C24750yX.areEqual(threadSummary.A1i, threadSummary2.A1i) || !C24750yX.areEqual(threadSummary.A21, threadSummary2.A21) || !C24750yX.areEqual(threadSummary.A0e, threadSummary2.A0e) || !C24750yX.areEqual(threadSummary.A0X, threadSummary2.A0X) || !C24750yX.areEqual(threadSummary.A1q, threadSummary2.A1q) || !C24750yX.areEqual(threadSummary.BJ5(), threadSummary2.BJ5()) || threadSummary.B0f() != threadSummary2.B0f() || !C24750yX.areEqual(threadSummary.A0f, threadSummary2.A0f) || !C24750yX.areEqual(threadSummary.A0m, threadSummary2.A0m) || !C24750yX.areEqual(threadSummary.A0w, threadSummary2.A0w)) {
            return false;
        }
        String strA00 = threadSummary.A0l != null ? AbstractC118605iD.A00(threadSummary) : null;
        String strA002 = threadSummary2.A0l != null ? AbstractC118605iD.A00(threadSummary2) : null;
        if (strA00 == null) {
            if (strA002 != null) {
                return false;
            }
        } else if (!strA00.equals(strA002)) {
            return false;
        }
        return threadSummary.A0J == threadSummary2.A0J && threadSummary.A0K == threadSummary2.A0K && C24750yX.areEqual(threadSummary.B6Y(), threadSummary2.B6Y()) && threadSummary.A2X == threadSummary2.A2X && threadSummary.A2Y == threadSummary2.A2Y && threadSummary.A04 == threadSummary2.A04 && C24750yX.areEqual(threadSummary.A23, threadSummary2.A23) && C24750yX.areEqual(threadSummary.A0d, threadSummary2.A0d) && C24750yX.areEqual(this.A06, c29b.A06) && C24750yX.areEqual(this.A03, c29b.A03) && C24750yX.areEqual(this.A09, c29b.A09) && C24750yX.areEqual(this.A05, c29b.A05) && C24750yX.areEqual(this.A04, c29b.A04);
    }
}
