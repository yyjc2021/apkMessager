package com.facebook.xapp.messaging.composer.audio.recordcontrols.fragments;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.composer.mediaclips.avataraudiomessages.msys.data.AvatarAudioMessagePose;
import com.facebook.messaging.composer.mediaclips.recordingcontrols.RecordingControlsDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import dalvik.annotation.optimization.NeverInline;
import p000X.A0M;
import p000X.A2I;
import p000X.A62;
import p000X.AbstractC186838qh;
import p000X.AbstractC29061Hl;
import p000X.AbstractC62092re;
import p000X.AbstractC93724aA;
import p000X.AnonymousClass001;
import p000X.BT5;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0RU;
import p000X.C139046fF;
import p000X.C187208rO;
import p000X.C187678sK;
import p000X.C18N;
import p000X.C18P;
import p000X.C199849cZ;
import p000X.C1C7;
import p000X.C205629pD;
import p000X.C207869ti;
import p000X.C209579xs;
import p000X.C209609xw;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C29931Lm;
import p000X.C54003QlR;
import p000X.C9XQ;
import p000X.EnumC139026fD;
import p000X.InterfaceC22102Afk;
import p000X.InterfaceC22258Aie;
import p000X.InterfaceExecutorC879147r;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public abstract class BaseRecordingControlsDialogFragment extends MigBottomSheetDialogFragment {
    public C139046fF A00;
    public MediaResource A01;
    public InterfaceC22258Aie A02;
    public C209579xs A03;
    public boolean A04;
    public A2I A05;
    public Long A06;

    @NeverInline
    public final C209579xs A1e() {
        C209579xs c209579xs = this.A03;
        if (c209579xs != null) {
            return c209579xs;
        }
        C24750yX.A0O("stateController");
        throw C0RU.createAndThrow();
    }

    @NeverInline
    public final A2I A1f() {
        Context context = getContext();
        if (context == null) {
            throw new NullPointerException();
        }
        A2I a2i = this.A05;
        if (a2i == null) {
            a2i = new A2I(context, new BT5(), this.A02, false);
        }
        if (this.A05 == null) {
            this.A05 = a2i;
        }
        return a2i;
    }

    public EnumC139026fD A1g() {
        String str;
        if (!(this instanceof XappRecordingControlsDialogFragment)) {
            RecordingControlsDialogFragment recordingControlsDialogFragment = (RecordingControlsDialogFragment) this;
            EnumC139026fD enumC139026fD = recordingControlsDialogFragment.A06;
            if (enumC139026fD != null) {
                return enumC139026fD;
            }
            A62 a62 = recordingControlsDialogFragment.A03;
            if (a62 != null) {
                C207869ti c207869ti = a62.A00;
                if (c207869ti == null) {
                    str = "audioComposerPreviewer";
                } else {
                    C54003QlR c54003QlR = c207869ti.A03;
                    if (c54003QlR != null && !c54003QlR.A0E() && c54003QlR.A04() != -1) {
                        return EnumC139026fD.A03;
                    }
                }
            }
            return EnumC139026fD.A02;
        }
        EnumC139026fD enumC139026fD2 = ((XappRecordingControlsDialogFragment) this).A05;
        if (enumC139026fD2 != null) {
            return enumC139026fD2;
        }
        str = "initialRecordingState";
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @NeverInline
    public final boolean A1h(MediaResource mediaResource) {
        Long l = this.A06;
        if (l != null) {
            return mediaResource != null && mediaResource.A08 >= l.longValue() - 500;
        }
        return false;
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        Long lValueOf;
        int iA02 = C0DX.A02(-450799376);
        super.onCreate(bundle);
        Bundle bundle2 = this.mArguments;
        C29931Lm c29931Lm = null;
        this.A01 = bundle2 != null ? (MediaResource) bundle2.getParcelable(AbstractC93724aA.A00(828)) : null;
        Bundle bundle3 = this.mArguments;
        if (bundle3 == null || (lValueOf = Long.valueOf(bundle3.getLong(AbstractC93724aA.A00(829)))) == null) {
            IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
            C0DX.A08(-1561573851, iA02);
            throw illegalStateExceptionA0O;
        }
        this.A06 = lValueOf;
        if (this.A04 && this.A00 == null) {
            this.A00 = (C139046fF) C272118f.A01(66259);
            FbUserSession fbUserSessionA0L = C18P.A0L(this);
            C139046fF c139046fF = this.A00;
            if (c139046fF != null) {
                Context contextRequireContext = requireContext();
                C24750yX.A0G(fbUserSessionA0L, 0);
                c139046fF.A02 = contextRequireContext;
                c139046fF.A03 = fbUserSessionA0L;
                C0M4 c0m4 = c139046fF.A0B.A00;
                c139046fF.A09 = !C24750yX.areEqual(((C209609xw) c0m4.get()).A00, AvatarAudioMessagePose.A0D);
                c139046fF.A07 = this;
                c139046fF.A04 = AbstractC29061Hl.A02(fbUserSessionA0L, 69369);
                C209609xw c209609xw = (C209609xw) c0m4.get();
                InterfaceC22102Afk interfaceC22102Afk = c139046fF.A0D;
                C24750yX.A0G(interfaceC22102Afk, 0);
                c209609xw.A05.add(interfaceC22102Afk);
                C209609xw c209609xw2 = (C209609xw) c0m4.get();
                Context contextA00 = FbInjector.A00();
                Integer num = C1C7.A00;
                Integer num2 = ((A0M) AbstractC186838qh.A07(69373, FbInjector.get(FbInjector.A00()), null)).A00;
                if (num2.intValue() == -1) {
                    num2 = null;
                }
                FbInjector.get(FbInjector.A00()).BBz();
                if (num2 != null) {
                    int iIntValue = num2.intValue();
                    c29931Lm = contextA00 != null ? new C29931Lm(contextA00, fbUserSessionA0L, iIntValue) : new C29931Lm(fbUserSessionA0L, iIntValue);
                }
                C9XQ c9xq = new C9XQ();
                c9xq.mLazyInjection = c29931Lm;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C199849cZ c199849cZ = (C199849cZ) c9xq.orNull();
                if (c199849cZ != null) {
                    C205629pD c205629pD = new C205629pD(c209609xw2);
                    MailboxFeature mailboxFeature = (MailboxFeature) c199849cZ.A01.getValue();
                    InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
                    MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                    C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new C187678sK(mailboxFeature, mailboxFutureImplA04, 6), false);
                    mailboxFutureImplA04.addResultCallback(new C187208rO(c205629pD, 4));
                }
            }
            A2I a2iA1f = A1f();
            C139046fF c139046fF2 = this.A00;
            a2iA1f.A02(fbUserSessionA0L, c139046fF2 != null ? ((C209609xw) C273418w.A0D(c139046fF2.A0B)).A00.A00() : null);
        }
        if (bundle != null) {
            A0z();
        }
        C0DX.A08(485176984, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-344896960);
        super.onDestroy();
        C139046fF c139046fF = this.A00;
        if (c139046fF != null) {
            C209609xw c209609xw = (C209609xw) C273418w.A0D(c139046fF.A0B);
            InterfaceC22102Afk interfaceC22102Afk = c139046fF.A0D;
            C24750yX.A0G(interfaceC22102Afk, 0);
            c209609xw.A05.remove(interfaceC22102Afk);
        }
        C0DX.A08(-910285665, iA02);
    }
}
