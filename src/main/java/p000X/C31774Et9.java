package p000X;

import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.common.dextricks.Constants;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.user.model.UserKey;
import com.facebook.wearable.common.comms.hera.shared.connectivity.datax.DataXConnectionTransportProvider;
import com.google.common.collect.ImmutableList;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import redex.C$StoreFenceHelper;

/* renamed from: X.Et9 */
/* loaded from: classes7.dex */
public final class C31774Et9 extends C0JW implements HRK, HPI, InterfaceC36379HQe {
    public HRK A00;
    public HPI A01;
    public InterfaceC36379HQe A02;
    public C31275Ejv A03;
    public Integer A04;
    public String A05;
    public String A06;
    public String A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;

    public /* synthetic */ C31774Et9(HRK hrk, HPI hpi, InterfaceC36379HQe interfaceC36379HQe, C31275Ejv c31275Ejv, Integer num, String str, String str2, String str3, DefaultConstructorMarker defaultConstructorMarker, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        C31776EtB c31776EtB = new C31776EtB(false, null);
        C9I2 c9i2 = new C9I2(null, null, null, 15, false, false);
        C31773Et8 c31773Et8 = new C31773Et8(null, null, null, null, null, null, null, null, null, null, null, null, null, C05A.A0E(), 0, 0, 0, false, false, false, false, false, false, false, false, false, false, false, false, false);
        this.A0C = false;
        this.A07 = null;
        this.A06 = null;
        this.A0D = false;
        this.A09 = false;
        this.A08 = false;
        this.A0B = false;
        this.A03 = null;
        this.A0A = false;
        this.A05 = null;
        this.A04 = null;
        this.A01 = c31776EtB;
        this.A02 = c9i2;
        this.A00 = c31773Et8;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static /* synthetic */ C31774Et9 A00(C31774Et9 c31774Et9, HRK hrk, HPI hpi, InterfaceC36379HQe interfaceC36379HQe, String str, int i, boolean z, boolean z2, boolean z3) {
        HRK hrk2 = hrk;
        HPI hpi2 = hpi;
        InterfaceC36379HQe interfaceC36379HQe2 = interfaceC36379HQe;
        String str2 = str;
        boolean z4 = z;
        boolean z5 = z3;
        boolean z6 = z2;
        boolean z7 = c31774Et9.A0C;
        String str3 = c31774Et9.A07;
        if ((i & 4) != 0) {
            str2 = c31774Et9.A06;
        }
        if ((i & 8) != 0) {
            z4 = c31774Et9.A0D;
        }
        if ((i & 16) != 0) {
            z6 = c31774Et9.A09;
        }
        if ((i & 32) != 0) {
            z5 = c31774Et9.A08;
        }
        boolean z8 = c31774Et9.A0B;
        C31275Ejv c31275Ejv = c31774Et9.A03;
        boolean z9 = c31774Et9.A0A;
        String str4 = c31774Et9.A05;
        Integer num = c31774Et9.A04;
        if ((i & EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH) != 0) {
            hpi2 = c31774Et9.A01;
        }
        if ((i & 4096) != 0) {
            interfaceC36379HQe2 = c31774Et9.A02;
        }
        if ((i & Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED) != 0) {
            hrk2 = c31774Et9.A00;
        }
        C24750yX.A0G(hpi2, 11);
        AbstractC22357AkI.A1Q(interfaceC36379HQe2, 12, hrk2);
        C31774Et9 c31774Et92 = new C31774Et9();
        c31774Et92.A0C = z7;
        c31774Et92.A07 = str3;
        c31774Et92.A06 = str2;
        c31774Et92.A0D = z4;
        c31774Et92.A09 = z6;
        c31774Et92.A08 = z5;
        c31774Et92.A0B = z8;
        c31774Et92.A03 = c31275Ejv;
        c31774Et92.A0A = z9;
        c31774Et92.A05 = str4;
        c31774Et92.A04 = num;
        c31774Et92.A01 = hpi2;
        c31774Et92.A02 = interfaceC36379HQe2;
        c31774Et92.A00 = hrk2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c31774Et92;
    }

    @Override // p000X.HRK
    public int AXP() {
        return this.A00.AXP();
    }

    @Override // p000X.HRK
    public ImmutableList AXQ() {
        return this.A00.AXQ();
    }

    @Override // p000X.InterfaceC36379HQe
    public BTN Aai() {
        return this.A02.Aai();
    }

    @Override // p000X.InterfaceC36379HQe
    public EnumC174368Cd Adb() {
        return this.A02.Adb();
    }

    @Override // p000X.HRK
    public boolean Ado() {
        return this.A00.Ado();
    }

    @Override // p000X.HPI
    public boolean Adr() {
        return this.A01.Adr();
    }

    @Override // p000X.HRK
    public UserKey Agz() {
        return this.A00.Agz();
    }

    @Override // p000X.HRK
    public String Ah0() {
        return this.A00.Ah0();
    }

    @Override // p000X.HRK
    public String Ai7() {
        return this.A00.Ai7();
    }

    @Override // p000X.HRK
    public int Aw1() {
        return this.A00.Aw1();
    }

    @Override // p000X.HRK
    public ImmutableList AwE() {
        return this.A00.AwE();
    }

    @Override // p000X.HRK
    public C31275Ejv AwZ() {
        return this.A03;
    }

    @Override // p000X.HRK
    public String Awg() {
        if (this.A04 == null) {
            return this.A00.Awg();
        }
        return null;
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
        return this.A00.Aym();
    }

    @Override // p000X.HRK
    public Map B4c() {
        return this.A00.B4c();
    }

    @Override // p000X.HRK
    public ImmutableList BBB() {
        return this.A00.BBB();
    }

    @Override // p000X.HPI
    public String BBC() {
        return this.A01.BBC();
    }

    @Override // p000X.HRK
    public HS4 BCw() {
        return this.A00.BCw();
    }

    @Override // p000X.HRK
    public boolean BDq() {
        return this.A00.BDq();
    }

    @Override // p000X.HRK
    public boolean BE3() {
        return this.A00.BE3();
    }

    @Override // p000X.InterfaceC36379HQe
    public boolean BE9() {
        return this.A02.BE9();
    }

    @Override // p000X.HRK
    public int BO9() {
        return this.A00.BO9();
    }

    @Override // p000X.HRK
    public HS6 BOt() {
        return this.A00.BOt();
    }

    @Override // p000X.HRK
    public boolean BVG() {
        return this.A00.BVG();
    }

    @Override // p000X.HRK
    public boolean BVV() {
        return this.A00.BVV();
    }

    @Override // p000X.HRK
    public boolean BVo() {
        return this.A00.BVo();
    }

    @Override // p000X.HRK
    public boolean BW8() {
        return this.A00.BW8();
    }

    @Override // p000X.HRK
    public boolean BW9() {
        return this.A00.BW9();
    }

    @Override // p000X.HRK
    public boolean BWa() {
        return this.A00.BWa();
    }

    @Override // p000X.HRK
    public boolean BYl() {
        return this.A0B;
    }

    @Override // p000X.InterfaceC36379HQe
    public boolean BYq() {
        return this.A02.BYq();
    }

    @Override // p000X.HRK
    public boolean BbG() {
        return this.A09;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C31774Et9) {
                C31774Et9 c31774Et9 = (C31774Et9) obj;
                if (this.A0C != c31774Et9.A0C || !C24750yX.areEqual(this.A07, c31774Et9.A07) || !C24750yX.areEqual(this.A06, c31774Et9.A06) || this.A0D != c31774Et9.A0D || this.A09 != c31774Et9.A09 || this.A08 != c31774Et9.A08 || this.A0B != c31774Et9.A0B || !C24750yX.areEqual(this.A03, c31774Et9.A03) || this.A0A != c31774Et9.A0A || !C24750yX.areEqual(this.A05, c31774Et9.A05) || this.A04 != c31774Et9.A04 || !C24750yX.areEqual(this.A01, c31774Et9.A01) || !C24750yX.areEqual(this.A02, c31774Et9.A02) || !C24750yX.areEqual(this.A00, c31774Et9.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA01 = (AbstractC56782gY.A01((AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01((((AbstractC93734aB.A06(this.A0C) + C18P.A05(this.A07)) * 31) + C18P.A05(this.A06)) * 31, this.A0D), this.A09), this.A08), this.A0B) + AnonymousClass001.A00(this.A03)) * 31, this.A0A) + C18P.A05(this.A05)) * 31;
        Integer num = this.A04;
        return C18N.A07(this.A00, AnonymousClass002.A03(this.A02, AnonymousClass002.A03(this.A01, (iA01 + (num != null ? 663556807 + num.intValue() : 0)) * 31)));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AdminDataViewModelImpl(isOnlyActiveAdminPhase=");
        sbA0k.append(this.A0C);
        sbA0k.append(", lobbyTitle=");
        sbA0k.append(this.A07);
        sbA0k.append(", lobbySubtitle=");
        sbA0k.append(this.A06);
        sbA0k.append(", shouldShowUnlockOrEndCallDialog=");
        sbA0k.append(this.A0D);
        sbA0k.append(", isAdminRingingBack=");
        sbA0k.append(this.A09);
        sbA0k.append(", hasPendingApprovals=");
        sbA0k.append(this.A08);
        sbA0k.append(", isLive=");
        sbA0k.append(this.A0B);
        sbA0k.append(", liveVideoLobby=");
        sbA0k.append(this.A03);
        sbA0k.append(", isAnonymousAllowed=");
        sbA0k.append(this.A0A);
        sbA0k.append(", adminId=");
        sbA0k.append(this.A05);
        sbA0k.append(", onlyActiveAdminCtaType=");
        sbA0k.append(this.A04 != null ? "TYPE_RECORDINGS" : StrictModeDI.empty);
        sbA0k.append(", shareLinkData=");
        sbA0k.append(this.A01);
        sbA0k.append(", videoSettingsData=");
        sbA0k.append(this.A02);
        sbA0k.append(", sharedData=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }

    public C31774Et9() {
        this(null, null, null, null, null, null, null, null, null, DataXConnectionTransportProvider.MAX_BYTES_PER_DATAX_BUFFER, false, false, false, false, false, false);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
