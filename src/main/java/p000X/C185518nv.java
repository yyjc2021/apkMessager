package p000X;

import android.app.ActivityManager;
import android.app.NotificationChannel;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Build;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.call.gen.CallParticipant;
import com.facebook.rsys.callinfo.gen.UserProfile;
import com.facebook.user.model.User;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* renamed from: X.8nv */
/* loaded from: classes5.dex */
public final class C185518nv implements InterfaceC22261Aih {
    public final int A00;
    public final Context A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C185538nx A0F;
    public final int A0G;
    public final C185548ny A0H;
    public final AnonymousClass119 A0I;
    public final String A0J;
    public final String A0K;
    public final boolean A0L;
    public final boolean A0M;

    public C185518nv(FbUserSession fbUserSession) {
        NotificationChannel notificationChannelA0D;
        NotificationChannel notificationChannelA0D2;
        C24750yX.A0G(fbUserSession, 1);
        this.A02 = fbUserSession;
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A01 = contextA00;
        this.A04 = AbstractC29061Hl.A02(fbUserSession, 65713);
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 66419);
        this.A0D = AbstractC29061Hl.A02(fbUserSession, 65584);
        this.A06 = C273518x.A00(65727);
        this.A08 = C273518x.A00(49204);
        this.A07 = C273318u.A00(66461);
        this.A09 = C273518x.A00(16710);
        this.A0C = C273518x.A00(68449);
        this.A0A = C273518x.A00(66069);
        this.A0B = C273518x.A00(68123);
        Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA002);
        this.A05 = C273318u.A01(contextA002, 67007);
        this.A0E = AbstractC29061Hl.A02(fbUserSession, 65744);
        int i = Build.VERSION.SDK_INT;
        this.A0L = i >= 33;
        this.A00 = contextA00.getColor(C01872._name_removed__res_0x7f1802a5);
        this.A0I = new C83953vD((C0NH) this.A06.A00.get(), "SecurePendingIntent");
        this.A0J = (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36318849045969550L) || (notificationChannelA0D2 = ((C40341pU) this.A0A.A00.get()).A0D(((C78753lI) this.A0B.A00.get()).A05(20023))) == null) ? null : notificationChannelA0D2.getId();
        this.A0K = (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36318849045969550L) || (notificationChannelA0D = ((C40341pU) this.A0A.A00.get()).A0D(((C78753lI) this.A0B.A00.get()).A05(20002))) == null) ? null : notificationChannelA0D.getId();
        this.A0F = new C185538nx(new C187988su(this, 5), new C186638qM(this, 48), new C186638qM(this, 49), new C186628qL(this, 0), new C186628qL(this, 1), C185528nw.A00, new C186588qH(this, 1), ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342160917661496545L), i >= 34, ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36318849045904013L), ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313480336317656L), false, true, ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36317908448916709L), false);
        this.A0H = ((Boolean) ((C174148Bf) C272118f.A01(66853)).A01.getValue()).booleanValue() ? new C185548ny(this) : null;
        this.A0M = true;
        this.A0G = R.raw.rtc_hi_ringtone;
    }

    public static final String A00(CallModel callModel, C185518nv c185518nv) throws Resources.NotFoundException {
        Context context;
        int i;
        Object[] objArr;
        String string;
        Context context2;
        int i2;
        String string2;
        UserProfile userProfile = callModel.selfParticipant.userProfile;
        String str = userProfile.name;
        if (callModel.remoteParticipants.size() > 1) {
            User userA00 = ((C48332Ba) C273418w.A0D(c185518nv.A0E)).A00(C18N.A0a(C8R2.A01(callModel).userId));
            if (userA00 != null) {
                context = c185518nv.A01;
                i = callModel.inviteRequestedVideo ? 2132032396 : 2132032394;
                objArr = new Object[1];
                string = ((C2NL) C272118f.A01(16776)).A01(userA00);
                objArr[0] = string;
                string2 = context.getString(i, objArr);
            } else {
                context2 = c185518nv.A01;
                i2 = 2132032397;
                if (!callModel.inviteRequestedVideo) {
                    i2 = 2132032395;
                }
                string2 = context2.getString(i2);
            }
        } else {
            if (userProfile.actorId != null && str != null) {
                return AbstractC165627oS.A14(c185518nv.A01, str, 2132032241);
            }
            if (Build.VERSION.SDK_INT < 31 || !((Boolean) c185518nv.A0F.A01.invoke()).booleanValue()) {
                context = c185518nv.A01;
                i = callModel.inviteRequestedVideo ? 2132032176 : 2132032169;
                objArr = new Object[1];
                string = context.getResources().getString(2132026101);
                objArr[0] = string;
                string2 = context.getString(i, objArr);
            } else {
                context2 = c185518nv.A01;
                i2 = 2132032177;
                if (!callModel.inviteRequestedVideo) {
                    i2 = 2132032170;
                }
                string2 = context2.getString(i2);
            }
        }
        C24750yX.A0F(string2);
        return string2;
    }

    public static final boolean A01(C185518nv c185518nv) {
        Object systemService;
        if (Build.VERSION.SDK_INT < 34 || ((Boolean) c185518nv.A0F.A00.invoke()).booleanValue()) {
            return true;
        }
        boolean zIsBackgroundRestricted = false;
        try {
            systemService = c185518nv.A01.getSystemService("activity");
        } catch (RuntimeException e) {
            C78343kV.A03.A01("MessengerRtcNotificationConfig", "Failed to get isBackgroundRestricted", e, new Object[0]);
        }
        if (systemService == null) {
            C24750yX.A0K(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
            throw C0RU.createAndThrow();
        }
        zIsBackgroundRestricted = ((ActivityManager) systemService).isBackgroundRestricted();
        return !zIsBackgroundRestricted;
    }

    @Override // p000X.InterfaceC22261Aih
    public void A5c(Context context, C1518078k c1518078k, AbstractC186988qx abstractC186988qx, String str) {
        if (C8JG.A03(AbstractC79973nY.A02(str))) {
            C8ML c8mlA00 = ((C8MG) C273418w.A0D(this.A07)).A00(context, C8MK.A03, str);
            c8mlA00.A09 = true;
            c8mlA00.A01 = 0L;
            Intent intentA00 = c8mlA00.A00();
            C072409y c072409y = new C072409y();
            c072409y.A0D(intentA00, context.getClassLoader());
            c072409y.A0A();
            c072409y.A08 = new C83953vD(C273418w.A06(this.A06), "SecurePendingIntent");
            c1518078k.A0C(c072409y.A01(context, 100, 134217728), context.getString(2132032353), AbstractC165617oR.A0D(this.A09).A04(EnumC34131dQ.A6a));
        }
    }

    @Override // p000X.InterfaceC22261Aih
    public Intent AJS(Context context, String str, boolean z, boolean z2) {
        C8ML c8mlA00 = ((C8MG) this.A07.A00.get()).A00(context, C8MK.A03, str);
        c8mlA00.A01 = ((C40531pn) ((C49W) this.A04.A00.get())).A03;
        c8mlA00.A06 = true;
        if (z && !z2) {
            c8mlA00.A05 = true;
        }
        return c8mlA00.A00();
    }

    @Override // p000X.InterfaceC22261Aih
    public Intent AK0(String str) {
        Intent intent = new Intent(((C104894vt) this.A08.A00.get()).A01("RTC_DECLINE_CALL_ACTION"));
        intent.putExtra("LOCAL_CALL_ID", str);
        intent.putExtra("CONTACT_ID", ((C40531pn) ((C49W) this.A04.A00.get())).A03);
        return intent;
    }

    @Override // p000X.InterfaceC22261Aih
    public Intent AKG(Context context, String str) {
        C8ML c8mlA00 = ((C8MG) C273418w.A0D(this.A07)).A00(context, C8MK.A03, str);
        c8mlA00.A07 = true;
        c8mlA00.A01 = 0L;
        return c8mlA00.A00();
    }

    @Override // p000X.InterfaceC22261Aih
    public Intent AKb(Context context, String str) {
        return ((C8MG) this.A07.A00.get()).A00(context, C8MK.A02, str).A00();
    }

    @Override // p000X.InterfaceC22261Aih
    public Intent ALD(Context context, String str) {
        return ((C8MG) this.A07.A00.get()).A00(context, C8MK.A03, str).A00();
    }

    @Override // p000X.InterfaceC22261Aih
    public int AWs(Context context) {
        return this.A00;
    }

    @Override // p000X.InterfaceC22261Aih
    public /* synthetic */ Function1 AXr() {
        return null;
    }

    @Override // p000X.InterfaceC22261Aih
    public int AZx() {
        return C01892.voip_titlebar_button_white_icon;
    }

    @Override // p000X.InterfaceC22261Aih
    public /* synthetic */ Bitmap AbR() {
        return null;
    }

    @Override // p000X.InterfaceC22261Aih
    public int AmA() {
        return C01892.voip_end_call_white;
    }

    @Override // p000X.InterfaceC22261Aih
    public boolean AmB() {
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342161858259466891L);
    }

    @Override // p000X.InterfaceC22261Aih
    public AnonymousClass119 Ami() {
        return this.A0I;
    }

    @Override // p000X.InterfaceC22261Aih
    public C185538nx AnK() {
        return this.A0F;
    }

    @Override // p000X.InterfaceC22261Aih
    public String Asp() {
        return this.A0J;
    }

    @Override // p000X.InterfaceC22261Aih
    public int Asq() {
        return 20023;
    }

    @Override // p000X.InterfaceC22261Aih
    public int Asr() {
        return this.A0G;
    }

    @Override // p000X.InterfaceC22261Aih
    public C185548ny B1D() {
        return this.A0H;
    }

    @Override // p000X.InterfaceC22261Aih
    public String B2V(CallModel callModel) {
        C24750yX.A0G(callModel, 0);
        int i = callModel.inCallState;
        return i != 0 ? i != 2 ? ((C185848of) C273418w.A0D(this.A05)).A05(callModel, false, true) : A00(callModel, this) : "";
    }

    @Override // p000X.InterfaceC22261Aih
    public String B2W(CallModel callModel) {
        String strAqh;
        C24750yX.A0G(callModel, 0);
        int size = callModel.remoteParticipants.size();
        ArrayList arrayList = callModel.remoteParticipants;
        if (arrayList.size() == 1) {
            strAqh = ((CallParticipant) AbstractC12100Xa.A0U(arrayList)).userProfile.name;
            if (strAqh == null) {
                strAqh = ((C40531pn) ((C49W) this.A04.A00.get())).A0E;
            }
        } else {
            strAqh = AbstractC165617oR.A0V(this.A04).Aqh();
        }
        boolean z = C8R2.A0K(callModel);
        if (strAqh == null || strAqh.length() == 0) {
            if (size == 1) {
                Context context = this.A01;
                strAqh = C18O.A0f(context, context.getString(2132018603), z ? 2132032467 : 2132031979);
            } else {
                strAqh = this.A01.getString(z ? 2132032129 : 2132032128);
            }
            C24750yX.A0C(strAqh);
        }
        return strAqh;
    }

    @Override // p000X.InterfaceC22261Aih
    public String B3J() {
        return this.A0K;
    }

    @Override // p000X.InterfaceC22261Aih
    public int B3K() {
        return 20002;
    }

    @Override // p000X.InterfaceC22261Aih
    public boolean BE4() {
        return this.A0M;
    }

    @Override // p000X.InterfaceC22261Aih
    public boolean BE7() {
        return C18N.A1X(C1CO.A03(), 72341877923389265L);
    }

    @Override // p000X.InterfaceC22261Aih
    public int BN8() {
        return C01892.voip_video_titlebar_button_white_icon;
    }

    @Override // p000X.InterfaceC22261Aih
    public boolean D9E() {
        if (!((C8BY) this.A03.A00.get()).A0v()) {
            ((C184928mq) this.A0C.A00.get()).A00.A00.get();
            if (AbstractC78853lW.A00()) {
                return true;
            }
        }
        return this.A0L;
    }
}
