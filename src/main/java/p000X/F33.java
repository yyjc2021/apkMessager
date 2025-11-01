package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.rtc.links.api.VideoChatLink;
import com.facebook.rtc.interfaces.RtcCallStartParams;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class F33 extends F3D implements HR4, HPJ, E83 {
    public Context A00;
    public LifecycleOwner A01;
    public LiveData A02;
    public MutableLiveData A03;
    public FbUserSession A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public C273418w A0C;
    public C31774Et9 A0D;
    public AbstractC89654Ge A0E;
    public C4H8 A0F;
    public C0K4 A0G;
    public C0K4 A0H;
    public C0K4 A0I;

    public static final String A00(F33 f33) throws Resources.NotFoundException {
        Resources resourcesA06;
        int i;
        Resources resourcesA062;
        int i2;
        Object[] objArr;
        String string;
        ImmutableList immutableList;
        String str;
        User userA0f;
        String strA01;
        if (!A04(f33)) {
            if (AbstractC34557GbU.A05(f33).A07().isEmpty()) {
                C273418w.A0G(f33.A06);
                int iA07 = AbstractC165627oS.A0j(f33.A0C).A07();
                resourcesA06 = AbstractC93744aC.A06(f33.A08);
                i = 2132018083;
                if (iA07 == 4) {
                }
                string = resourcesA06.getString(i);
                C24750yX.A0C(string);
                return string;
            }
            ArrayList arrayListA07 = AbstractC34557GbU.A05(f33).A07();
            if (arrayListA07.size() >= 3) {
                resourcesA062 = AbstractC93744aC.A06(f33.A08);
                i2 = 2132018081;
                objArr = new Object[]{arrayListA07.get(0), arrayListA07.get(1), arrayListA07.get(2)};
            } else if (arrayListA07.size() == 2) {
                resourcesA062 = AbstractC93744aC.A06(f33.A08);
                i2 = 2132018080;
                objArr = new Object[]{arrayListA07.get(0), arrayListA07.get(1)};
            } else {
                if (arrayListA07.size() != 1) {
                    return null;
                }
                resourcesA062 = AbstractC93744aC.A06(f33.A08);
                i2 = 2132018082;
                objArr = new Object[]{arrayListA07.get(0)};
            }
            return resourcesA062.getString(i2, objArr);
        }
        RtcCallStartParams rtcCallStartParams = AbstractC165637oT.A0m(f33.A09).A08;
        if (rtcCallStartParams != null && (immutableList = rtcCallStartParams.A06) != null && (str = (String) C18N.A0p(immutableList)) != null && (userA0f = ECI.A0f((C48332Ba) C273418w.A0D(f33.A0A), str)) != null && (strA01 = ((C2NL) C273418w.A0D(f33.A0B)).A01(userA0f)) != null) {
            string = AbstractC93744aC.A0l(AbstractC93744aC.A06(f33.A08), strA01, 2132032190);
            C24750yX.A0C(string);
            return string;
        }
        resourcesA06 = AbstractC93744aC.A06(f33.A08);
        i = 2132018079;
        string = resourcesA06.getString(i);
        C24750yX.A0C(string);
        return string;
    }

    public static final void A01(F33 f33) {
        if (AbstractC165627oS.A0j(f33.A0C).A01 == null || AbstractC165627oS.A0j(f33.A0C).A07() != 4) {
            return;
        }
        C31774Et9 c31774Et9 = f33.A0D;
        C40611px c40611pxA0j = AbstractC165627oS.A0j(f33.A0C);
        VideoChatLink videoChatLink = c40611pxA0j.A01;
        boolean z = true;
        if (videoChatLink != null) {
            EnumC32488FMg enumC32488FMg = videoChatLink.A04;
            if (!c40611pxA0j.A0F() ? enumC32488FMg == EnumC32488FMg.OPEN : enumC32488FMg != EnumC32488FMg.LOCKED_BY_OWNER) {
                z = false;
            }
        }
        C31774Et9 c31774Et9A00 = C31774Et9.A00(c31774Et9, null, null, null, null, 16375, z, false, false);
        f33.A0D = c31774Et9A00;
        f33.A03.postValue(c31774Et9A00);
    }

    public static final void A02(F33 f33) {
        C31774Et9 c31774Et9A00 = C31774Et9.A00(f33.A0D, null, null, null, null, 16351, false, false, f33.A03());
        f33.A0D = c31774Et9A00;
        f33.A03.postValue(c31774Et9A00);
    }

    private final boolean A03() {
        C273418w.A0G(this.A07);
        return C189648wY.A00(this.A04) && !((C4FH) C273418w.A0D(this.A05)).AdJ(C1q6.PENDING_APPROVAL).isEmpty();
    }

    public static final boolean A04(F33 f33) {
        ImmutableList immutableList;
        RtcCallStartParams rtcCallStartParams = AbstractC165637oT.A0m(f33.A09).A08;
        return (rtcCallStartParams == null || (immutableList = rtcCallStartParams.A06) == null || immutableList.isEmpty() || AbstractC165627oS.A0j(f33.A0C).A04) ? false : true;
    }

    @Override // p000X.HPJ
    public Integer AQk(boolean z) {
        return ((C9RT) this.A0I.getValue()).AQk(z);
    }

    @Override // p000X.HR4
    public C34195GBy B7v() {
        return AbstractC34557GbU.A05(this).A0J;
    }

    @Override // p000X.HR4
    public C34195GBy B7w() {
        return AbstractC34557GbU.A05(this).A0K;
    }

    @Override // p000X.HR4
    public void BPg() {
        AbstractC34557GbU.A05(this).BPg();
    }

    @Override // p000X.HR4
    public void BQR() {
        AbstractC34557GbU.A05(this).BQR();
    }

    @Override // p000X.HR4
    public void Bct() {
        AbstractC34557GbU.A05(this).Bct();
    }

    @Override // p000X.HR4
    public void Bdd() {
        AbstractC34557GbU.A05(this).Bdd();
    }

    @Override // p000X.HR4
    public void Csu(String str) {
        AbstractC34557GbU.A05(this).Csu(str);
    }

    @Override // p000X.E83
    public void D7E(Context context, View view, C31774Et9 c31774Et9) {
        C24750yX.A0G(context, 1);
        ((C35271GpE) this.A0H.getValue()).D7E(context, view, c31774Et9);
    }

    @Override // p000X.HPJ
    public ListenableFuture DEO() {
        return ((C9RT) this.A0I.getValue()).DEO();
    }

    @Override // p000X.HR4
    public ListenableFuture DFK() {
        return AbstractC34557GbU.A05(this).DFK();
    }

    @Override // p000X.AbstractC34557GbU
    public void onAttach() throws Resources.NotFoundException {
        User user;
        AbstractC165627oS.A0j(this.A0C).A0C(this.A0E);
        ((InterfaceC89804Gu) C273418w.A0D(this.A05)).A6Q(this.A0F);
        C31774Et9 c31774Et9 = this.A0D;
        boolean zA1P = AnonymousClass001.A1P(AbstractC165627oS.A0j(this.A0C).A07(), 4);
        C273418w.A0G(this.A06);
        String strA06 = AbstractC34557GbU.A05(this).A06();
        String strA00 = A00(this);
        boolean zA04 = A04(this);
        C31773Et8 c31773Et8A04 = AbstractC34557GbU.A05(this).A04();
        boolean zA03 = A03();
        boolean zA0G = AbstractC165627oS.A0j(AbstractC34557GbU.A05(this).A0G).A0G();
        VideoChatLink videoChatLinkA02 = F3B.A02(AbstractC34557GbU.A05(this));
        C31275Ejv c31275Ejv = videoChatLinkA02 != null ? videoChatLinkA02.A05 : null;
        VideoChatLink videoChatLink = AbstractC165627oS.A0j(this.A0C).A01;
        String str = null;
        if (videoChatLink != null && (user = videoChatLink.A06) != null) {
            str = user.A17;
        }
        C273418w.A0G(this.A06);
        boolean z = c31774Et9.A0D;
        boolean z2 = c31774Et9.A0A;
        HPI hpi = c31774Et9.A01;
        InterfaceC36379HQe interfaceC36379HQe = c31774Et9.A02;
        C24750yX.A0G(hpi, 11);
        AbstractC22357AkI.A1Q(interfaceC36379HQe, 12, c31773Et8A04);
        C31774Et9 c31774Et92 = new C31774Et9();
        c31774Et92.A0C = zA1P;
        c31774Et92.A07 = strA06;
        c31774Et92.A06 = strA00;
        c31774Et92.A0D = z;
        c31774Et92.A09 = zA04;
        c31774Et92.A08 = zA03;
        c31774Et92.A0B = zA0G;
        c31774Et92.A03 = c31275Ejv;
        c31774Et92.A0A = z2;
        c31774Et92.A05 = str;
        c31774Et92.A04 = null;
        c31774Et92.A01 = hpi;
        c31774Et92.A02 = interfaceC36379HQe;
        c31774Et92.A00 = c31773Et8A04;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0D = c31774Et92;
        this.A03.postValue(c31774Et92);
        A01(this);
    }

    @Override // p000X.AbstractC34557GbU
    public void onDetach() {
        AbstractC165627oS.A0j(this.A0C).A0D(this.A0E);
        ((InterfaceC89804Gu) C273418w.A0D(this.A05)).Coy(this.A0F);
    }
}
