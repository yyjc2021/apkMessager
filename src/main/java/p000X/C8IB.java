package p000X;

import android.app.Activity;
import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.avatar.AvatarImplementation;
import dalvik.annotation.optimization.NeverInline;
import java.lang.ref.WeakReference;

/* renamed from: X.8IB, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8IB {
    public EffectItem A00;
    public C206019pw A01;
    public final Context A03;
    public final FbUserSession A04;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0E = C273518x.A00(16436);
    public final C273418w A0D = C273518x.A00(98454);
    public final C273418w A05 = C273518x.A00(16424);
    public final C273418w A0C = C273518x.A00(65727);
    public final C4GR A0F = new C4GR() { // from class: X.8IC
        @Override // p000X.C4GR
        public void C2W(Throwable th) {
            C8IB c8ib = this.A00;
            ((C201669ha) AbstractC29061Hl.A06(c8ib.A04, 67108)).A02("metadata_loading_failure", th.toString());
            C206019pw c206019pw = c8ib.A01;
            if (c206019pw == null) {
                C24750yX.A0O("stateUpdateDelegate");
                throw C0RU.createAndThrow();
            }
            c206019pw.A00.A0D(th);
        }

        @Override // p000X.C4GR
        public void C2a(EffectItem effectItem, boolean z) {
            C8IB c8ib = this.A00;
            ((C201669ha) AbstractC29061Hl.A06(c8ib.A04, 67108)).A01(z ? "network" : "cache");
            C8IB.A04(effectItem, c8ib);
        }
    };
    public WeakReference A02 = new WeakReference(null);

    public C8IB(FbUserSession fbUserSession, Context context) {
        this.A03 = context;
        this.A04 = fbUserSession;
        this.A0B = AbstractC29061Hl.A00(context, fbUserSession, 66451);
        this.A09 = AbstractC29061Hl.A00(context, fbUserSession, 65715);
        this.A08 = AbstractC29061Hl.A00(context, fbUserSession, 66419);
        this.A06 = AbstractC29061Hl.A00(context, fbUserSession, 114751);
        this.A07 = C273318u.A01(context, 69391);
        this.A0A = AbstractC29061Hl.A00(context, fbUserSession, 68174);
    }

    @NeverInline
    public static final C8I7 A00(C8IB c8ib) {
        return (C8I7) AbstractC29061Hl.A04(c8ib.A03, c8ib.A04, 66475);
    }

    private final void A01() {
        C273418w.A07(this.A05).A01();
        InterfaceC22260Aig interfaceC22260AigA00 = C8QT.A00(this.A0B);
        if (interfaceC22260AigA00 != null) {
            interfaceC22260AigA00.CoE(C0RG.A09);
        } else {
            C273418w.A06(this.A0C).DBH(C09D.A00("AvatarInRtcController", "effectManager was null when removing effect"));
        }
    }

    public static final void A02(EffectItem effectItem, C8IB c8ib) {
        if (c8ib.A02.get() != null) {
            A03(effectItem, c8ib);
        } else {
            c8ib.A00 = effectItem;
            C78343kV.A03.A05("AvatarInRtcController", "activity is still null, will try to apply when it is set", C18N.A1Z());
        }
    }

    public static final void A03(EffectItem effectItem, C8IB c8ib) {
        EffectItem effectItem2;
        C273418w.A07(c8ib.A05).A01();
        C8I7 c8i7A00 = A00(c8ib);
        if (c8i7A00.A03 == C8I9.A04 && (effectItem2 = c8i7A00.A02) != null && effectItem2.A01() == effectItem.A01()) {
            AnonymousClass949 anonymousClass949 = new AnonymousClass949(effectItem, c8ib, 5);
            Activity activity = (Activity) c8ib.A02.get();
            if (activity != null) {
                AbstractC165627oS.A0v(c8ib.A08).A0r(false);
                if (((C40531pn) C273418w.A0D(c8ib.A09)).A09 == C0RG.A00) {
                    anonymousClass949.onSuccess(C8FE.A04);
                } else {
                    ((C8GQ) C273418w.A0D(c8ib.A0A)).A03(activity, anonymousClass949, "AvatarInRtcController_start_video_for_avatar", false, false);
                }
            }
        }
    }

    public static final void A04(EffectItem effectItem, C8IB c8ib) {
        C273418w.A07(c8ib.A05).A01();
        C8I9 c8i9 = A00(c8ib).A03;
        C8I9 c8i92 = C8I9.A04;
        if (c8i9 == c8i92) {
            C206019pw c206019pw = c8ib.A01;
            if (c206019pw == null) {
                C24750yX.A0O("stateUpdateDelegate");
                throw C0RU.createAndThrow();
            }
            C8I7 c8i7 = c206019pw.A00;
            if (c8i7.A03 == c8i92) {
                C8I7.A02(effectItem, c8i7);
            }
            C273418w.A0E(c8ib.A0E).execute(new AS4(effectItem, c8ib));
        }
    }

    public static final void A05(C8IB c8ib) {
        C8I7 c8i7A00 = A00(c8ib);
        C175338Gh c175338Gh = (C175338Gh) AbstractC29061Hl.A04(c8ib.A03, c8ib.A04, 66073);
        C78353kW c78353kW = C78343kV.A03;
        C8I9 c8i9 = c8i7A00.A03;
        C0M4 c0m4 = c8ib.A09.A00;
        Boolean boolValueOf = Boolean.valueOf(((C40531pn) c0m4.get()).BYq());
        C0M4 c0m42 = c8ib.A08.A00;
        c78353kW.A05("AvatarInRtcController", "state: %s / isLocalVideoOn: %b / hasMultipleCameras: %b / cameraFacing: %s", c8i9, boolValueOf, Boolean.valueOf(((C8BY) c0m42.get()).A1T.A01()), c175338Gh.A00);
        if (c8i7A00.A03 == C8I9.A03 && ((C40531pn) c0m4.get()).BYq() && ((C8BY) c0m42.get()).A1T.A01() && c175338Gh.A00 == EnumC174368Cd.BACK) {
            C206019pw c206019pw = c8ib.A01;
            if (c206019pw == null) {
                C24750yX.A0O("stateUpdateDelegate");
                throw C0RU.createAndThrow();
            }
            for (AbstractC200789fr abstractC200789fr : c206019pw.A00.A0Q) {
                if (abstractC200789fr instanceof C9RG) {
                    C9RG c9rg = (C9RG) abstractC200789fr;
                    if (4 - c9rg.f691$t == 0) {
                        AvatarImplementation avatarImplementation = (AvatarImplementation) c9rg.A00;
                        AbstractC93754aD.A0I(avatarImplementation.A04).post(new AQJ(avatarImplementation));
                    }
                }
            }
            ((C8BY) c0m42.get()).A0Z();
        }
    }

    public final void A06() {
        Activity activity;
        C273418w.A07(this.A05).A01();
        ((C2WE) AbstractC29061Hl.A04(this.A03, this.A04, 66241)).A01(this.A0F);
        C206019pw c206019pw = this.A01;
        if (c206019pw == null) {
            C24750yX.A0O("stateUpdateDelegate");
            throw C0RU.createAndThrow();
        }
        if (!c206019pw.A00.A08) {
            ((C8GQ) C273418w.A0D(this.A0A)).A02("AvatarInRtcController_avatar_mode_off");
            AbstractC165627oS.A0v(this.A08).A0r(true);
            A01();
        } else {
            A01();
            if (((C40531pn) C273418w.A0D(this.A09)).A09 == C0RG.A00 || (activity = (Activity) this.A02.get()) == null) {
                return;
            }
            AbstractC165627oS.A0v(this.A08).A0r(false);
            ((C8GQ) C273418w.A0D(this.A0A)).A03(activity, null, "AvatarInRtcController_start_video_for_avatar", false, false);
        }
    }
}
