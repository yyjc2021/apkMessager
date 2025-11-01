package p000X;

import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.common.dextricks.Constants;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import redex.C$StoreFenceHelper;

/* renamed from: X.EtA */
/* loaded from: classes7.dex */
public final class C31775EtA extends C0JW implements HRK, InterfaceC36379HQe, HPI {
    public int A00;
    public HRK A01;
    public HPI A02;
    public InterfaceC36379HQe A03;
    public C31275Ejv A04;
    public String A05;
    public String A06;
    public String A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;

    public /* synthetic */ C31775EtA(HRK hrk, HPI hpi, InterfaceC36379HQe interfaceC36379HQe, C31275Ejv c31275Ejv, String str, String str2, String str3, DefaultConstructorMarker defaultConstructorMarker, int i, int i2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        C9I2 c9i2 = new C9I2(null, null, null, 15, false, false);
        C31773Et8 c31773Et8 = new C31773Et8(null, null, null, null, null, null, null, null, null, null, null, null, null, C05A.A0E(), 0, 0, 0, false, false, false, false, false, false, false, false, false, false, false, false, false);
        C31776EtB c31776EtB = new C31776EtB(false, null);
        this.A08 = false;
        this.A0A = false;
        this.A09 = false;
        this.A05 = null;
        this.A07 = null;
        this.A06 = null;
        this.A0C = false;
        this.A04 = null;
        this.A0D = false;
        this.A0B = false;
        this.A0E = true;
        this.A00 = 0;
        this.A03 = c9i2;
        this.A01 = c31773Et8;
        this.A02 = c31776EtB;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static /* synthetic */ C31775EtA A00(C31775EtA c31775EtA, HRK hrk, InterfaceC36379HQe interfaceC36379HQe, C31275Ejv c31275Ejv, String str, String str2, String str3, int i, int i2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        HRK hrk2 = hrk;
        InterfaceC36379HQe interfaceC36379HQe2 = interfaceC36379HQe;
        C31275Ejv c31275Ejv2 = c31275Ejv;
        String str4 = str;
        String str5 = str2;
        String str6 = str3;
        int i3 = i;
        boolean z8 = z;
        boolean z9 = z2;
        boolean z10 = z3;
        boolean z11 = z4;
        boolean z12 = z5;
        boolean z13 = z6;
        boolean z14 = z7;
        if ((i2 & 1) != 0) {
            z8 = c31775EtA.A08;
        }
        if ((i2 & 2) != 0) {
            z9 = c31775EtA.A0A;
        }
        if ((i2 & 4) != 0) {
            z10 = c31775EtA.A09;
        }
        if ((i2 & 8) != 0) {
            str4 = c31775EtA.A05;
        }
        if ((i2 & 16) != 0) {
            str5 = c31775EtA.A07;
        }
        if ((i2 & 32) != 0) {
            str6 = c31775EtA.A06;
        }
        if ((i2 & 64) != 0) {
            z11 = c31775EtA.A0C;
        }
        if ((i2 & 128) != 0) {
            c31275Ejv2 = c31775EtA.A04;
        }
        if ((i2 & 256) != 0) {
            z12 = c31775EtA.A0D;
        }
        if ((i2 & 512) != 0) {
            z13 = c31775EtA.A0B;
        }
        if ((i2 & 1024) != 0) {
            z14 = c31775EtA.A0E;
        }
        if ((i2 & EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH) != 0) {
            i3 = c31775EtA.A00;
        }
        if ((i2 & 4096) != 0) {
            interfaceC36379HQe2 = c31775EtA.A03;
        }
        if ((i2 & Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED) != 0) {
            hrk2 = c31775EtA.A01;
        }
        HPI hpi = c31775EtA.A02;
        AbstractC22357AkI.A1Q(interfaceC36379HQe2, 12, hrk2);
        C24750yX.A0G(hpi, 14);
        C31775EtA c31775EtA2 = new C31775EtA();
        c31775EtA2.A08 = z8;
        c31775EtA2.A0A = z9;
        c31775EtA2.A09 = z10;
        c31775EtA2.A05 = str4;
        c31775EtA2.A07 = str5;
        c31775EtA2.A06 = str6;
        c31775EtA2.A0C = z11;
        c31775EtA2.A04 = c31275Ejv2;
        c31775EtA2.A0D = z12;
        c31775EtA2.A0B = z13;
        c31775EtA2.A0E = z14;
        c31775EtA2.A00 = i3;
        c31775EtA2.A03 = interfaceC36379HQe2;
        c31775EtA2.A01 = hrk2;
        c31775EtA2.A02 = hpi;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c31775EtA2;
    }

    @Override // p000X.HRK
    public int AXP() {
        return this.A01.AXP();
    }

    @Override // p000X.HRK
    public ImmutableList AXQ() {
        return this.A01.AXQ();
    }

    @Override // p000X.InterfaceC36379HQe
    public BTN Aai() {
        return this.A03.Aai();
    }

    @Override // p000X.InterfaceC36379HQe
    public EnumC174368Cd Adb() {
        return this.A03.Adb();
    }

    @Override // p000X.HRK
    public boolean Ado() {
        return this.A01.Ado();
    }

    @Override // p000X.HPI
    public boolean Adr() {
        return this.A02.Adr();
    }

    @Override // p000X.HRK
    public UserKey Agz() {
        return this.A01.Agz();
    }

    @Override // p000X.HRK
    public String Ah0() {
        return this.A01.Ah0();
    }

    @Override // p000X.HRK
    public String Ai7() {
        return this.A01.Ai7();
    }

    @Override // p000X.HRK
    public int Aw1() {
        return this.A01.Aw1();
    }

    @Override // p000X.HRK
    public ImmutableList AwE() {
        return this.A01.AwE();
    }

    @Override // p000X.HRK
    public C31275Ejv AwZ() {
        return this.A04;
    }

    @Override // p000X.HRK
    public String Awg() {
        return this.A01.Awg();
    }

    @Override // p000X.HRK
    public String Awh() {
        return this.A06;
    }

    @Override // p000X.HRK
    public String Awi() {
        return this.A07;
    }

    @Override // p000X.HRK
    public HS5 Aym() {
        return this.A01.Aym();
    }

    @Override // p000X.HRK
    public Map B4c() {
        return this.A01.B4c();
    }

    @Override // p000X.HRK
    public ImmutableList BBB() {
        return this.A01.BBB();
    }

    @Override // p000X.HPI
    public String BBC() {
        return this.A02.BBC();
    }

    @Override // p000X.HRK
    public HS4 BCw() {
        return this.A01.BCw();
    }

    @Override // p000X.HRK
    public boolean BDq() {
        return this.A01.BDq();
    }

    @Override // p000X.HRK
    public boolean BE3() {
        return this.A01.BE3();
    }

    @Override // p000X.InterfaceC36379HQe
    public boolean BE9() {
        return this.A03.BE9();
    }

    @Override // p000X.HRK
    public int BO9() {
        return this.A00;
    }

    @Override // p000X.HRK
    public HS6 BOt() {
        return this.A01.BOt();
    }

    @Override // p000X.HRK
    public boolean BVG() {
        return this.A01.BVG();
    }

    @Override // p000X.HRK
    public boolean BVV() {
        return this.A01.BVV();
    }

    @Override // p000X.HRK
    public boolean BVo() {
        return this.A01.BVo();
    }

    @Override // p000X.HRK
    public boolean BW8() {
        return this.A01.BW8();
    }

    @Override // p000X.HRK
    public boolean BW9() {
        return this.A01.BW9();
    }

    @Override // p000X.HRK
    public boolean BWa() {
        return this.A01.BWa();
    }

    @Override // p000X.HRK
    public boolean BYl() {
        return this.A0C;
    }

    @Override // p000X.InterfaceC36379HQe
    public boolean BYq() {
        return this.A03.BYq();
    }

    @Override // p000X.HRK
    public boolean BbG() {
        return this.A0D;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C31775EtA) {
                C31775EtA c31775EtA = (C31775EtA) obj;
                if (this.A08 != c31775EtA.A08 || this.A0A != c31775EtA.A0A || this.A09 != c31775EtA.A09 || !C24750yX.areEqual(this.A05, c31775EtA.A05) || !C24750yX.areEqual(this.A07, c31775EtA.A07) || !C24750yX.areEqual(this.A06, c31775EtA.A06) || this.A0C != c31775EtA.A0C || !C24750yX.areEqual(this.A04, c31775EtA.A04) || this.A0D != c31775EtA.A0D || this.A0B != c31775EtA.A0B || this.A0E != c31775EtA.A0E || this.A00 != c31775EtA.A00 || !C24750yX.areEqual(this.A03, c31775EtA.A03) || !C24750yX.areEqual(this.A01, c31775EtA.A01) || !C24750yX.areEqual(this.A02, c31775EtA.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A02, AnonymousClass002.A03(this.A01, AnonymousClass002.A03(this.A03, (AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01((AbstractC56782gY.A01((((((AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC93734aB.A06(this.A08), this.A0A), this.A09) + C18P.A05(this.A05)) * 31) + C18P.A05(this.A07)) * 31) + C18P.A05(this.A06)) * 31, this.A0C) + AbstractC93734aB.A02(this.A04)) * 31, this.A0D), this.A0B), this.A0E) + this.A00) * 31)));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("JoinerDataViewModel(isConnectingAfterRing=");
        sbA0k.append(this.A08);
        sbA0k.append(", isFirstJoinerRinging=");
        sbA0k.append(this.A0A);
        sbA0k.append(", isFirstActiveJoinerPhase=");
        sbA0k.append(this.A09);
        sbA0k.append(", firstActiveJoinerId=");
        sbA0k.append(this.A05);
        sbA0k.append(", lobbyTitle=");
        sbA0k.append(this.A07);
        sbA0k.append(", lobbySubtitle=");
        sbA0k.append(this.A06);
        sbA0k.append(", isLive=");
        sbA0k.append(this.A0C);
        sbA0k.append(", liveVideoLobby=");
        sbA0k.append(this.A04);
        sbA0k.append(", isPendingJoinApproval=");
        sbA0k.append(this.A0D);
        sbA0k.append(", isHostPresent=");
        sbA0k.append(this.A0B);
        sbA0k.append(", shouldShowParticipants=");
        sbA0k.append(this.A0E);
        sbA0k.append(", viewerCount=");
        sbA0k.append(this.A00);
        sbA0k.append(", videoSettingsData=");
        sbA0k.append(this.A03);
        sbA0k.append(", sharedData=");
        sbA0k.append(this.A01);
        sbA0k.append(", shareLinkData=");
        return AnonymousClass001.A0a(this.A02, sbA0k);
    }

    public C31775EtA() {
        this(null, null, null, null, null, null, null, null, 0, 32767, false, false, false, false, false, false, false);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
