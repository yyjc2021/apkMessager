package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.publicchats.messageaspage.components.JoinAsPageDisclaimerBottomsheet;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.commmunitymessaging.role.participantmetadata.CommunityRoleParticipantMetadata;
import com.facebook.xapp.messaging.composer.datasource.event.DataSourceComposerEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.replacement.event.CtaClickEvent;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes5.dex */
public final class AJq implements InterfaceC164527mK {
    public HashSet A00;
    public boolean A01;
    public final C0X0 A02;
    public final FbUserSession A03;
    public final ThreadKey A04;
    public final C146906tL A05 = new C146906tL();

    @NeverInline
    public AJq(C207389sp c207389sp) {
        ThreadKey threadKey = c207389sp.A02;
        Preconditions.checkNotNull(threadKey);
        this.A04 = threadKey;
        C0X0 c0x0 = c207389sp.A00;
        Preconditions.checkNotNull(c0x0);
        this.A02 = c0x0;
        FbUserSession fbUserSession = c207389sp.A01;
        Preconditions.checkNotNull(fbUserSession);
        this.A03 = fbUserSession;
        this.A00 = null;
    }

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A00;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSetA0y = AnonymousClass001.A0y(new Class[]{DataSourceComposerEvent.class, CtaClickEvent.class});
        this.A00 = hashSetA0y;
        return hashSetA0y;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "MessageAsPageCtaHandlerPlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        Object next;
        String str;
        if (composerEvent instanceof DataSourceComposerEvent) {
            Object obj = ((DataSourceComposerEvent) composerEvent).A00;
            if (obj instanceof C60X) {
                if (!this.A01) {
                    this.A01 = true;
                }
                C146906tL c146906tL = this.A05;
                C24750yX.A0I(obj, c146906tL);
                c146906tL.A00 = obj;
                return;
            }
        }
        if (composerEvent instanceof CtaClickEvent) {
            if (!this.A01) {
                this.A01 = true;
            }
            CtaClickEvent ctaClickEvent = (CtaClickEvent) composerEvent;
            FbUserSession fbUserSession = this.A03;
            ThreadKey threadKey = this.A04;
            C0X0 c0x0 = this.A02;
            C60X c60x = (C60X) this.A05.A00;
            C24750yX.A0G(ctaClickEvent, 0);
            C24750yX.A0G(fbUserSession, 1);
            C24750yX.A0G(threadKey, 2);
            C18O.A1M(c0x0, 3, c60x);
            int iOrdinal = ctaClickEvent.A00.AX7().ordinal();
            if (iOrdinal != 35) {
                if (iOrdinal != 95) {
                    if (iOrdinal == 96) {
                        C18N.A1I(C273418w.A0A(((C209339xO) C272118f.A01(69438)).A02), C1DM.A1C, true);
                        ((C52749Psk) C1C7.A02(null, fbUserSession, 147589)).A00(threadKey, C0RG.A0C);
                        C22369AkV.A08(AbstractC165607oQ.A12(threadKey), C18O.A0x("already_joined_as_member", ConstantsKt.CAMERA_ID_BACK), 330, 30, C22369AkV.A00());
                        return;
                    }
                    return;
                }
                C52749Psk c52749Psk = (C52749Psk) C1C7.A02(null, fbUserSession, 147589);
                c52749Psk.A00(threadKey, C0RG.A01);
                C209339xO c209339xO = (C209339xO) C272118f.A01(69438);
                long j = threadKey.A04;
                c209339xO.A00(fbUserSession, new C187678sK(threadKey, c52749Psk, 11), "THREAD_VIEW_MESSAGE_AS_PAGE_BUTTON", j);
                C24750yX.A0G(C0RG.A0Y, 2);
                C22369AkV.A08(Long.valueOf(j), C18O.A0x("already_joined_as_member", ConstantsKt.CAMERA_ID_BACK), 329, 166, C22369AkV.A00());
                return;
            }
            ImmutableList immutableList = c60x.A04;
            if (immutableList != null) {
                Iterator<E> it = immutableList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    CommunityRoleParticipantMetadata communityRoleParticipantMetadata = (CommunityRoleParticipantMetadata) ((C5W0) next).A02().A00(CommunityRoleParticipantMetadata.A01);
                    if ((communityRoleParticipantMetadata != null ? communityRoleParticipantMetadata.A00 : null) == EnumC182658ij.A02) {
                        break;
                    }
                }
                C5W0 c5w0 = (C5W0) next;
                if (c5w0 != null) {
                    HeterogeneousMap heterogeneousMapA00 = c60x.A00();
                    AnonymousClass289 anonymousClass289 = C1515273d.A02;
                    C1515273d c1515273d = (C1515273d) heterogeneousMapA00.A00(anonymousClass289);
                    if (c1515273d == null || (str = c1515273d.A00) == null) {
                        return;
                    }
                    C1515273d c1515273d2 = (C1515273d) heterogeneousMapA00.A00(anonymousClass289);
                    String str2 = c1515273d2 != null ? c1515273d2.A01 : null;
                    C202869jo c202869jo = JoinAsPageDisclaimerBottomsheet.A03;
                    String str3 = c5w0.A07;
                    C24750yX.A0C(str3);
                    JoinAsPageDisclaimerBottomsheet joinAsPageDisclaimerBottomsheet = new JoinAsPageDisclaimerBottomsheet();
                    AbstractC165637oT.A13(C18N.A0G(), joinAsPageDisclaimerBottomsheet, str3, str, str2);
                    joinAsPageDisclaimerBottomsheet.A0x(c0x0, "JoinAsPageDisclaimerBottomsheet");
                }
            }
        }
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (z || this.A01) {
            return;
        }
        this.A01 = true;
    }
}
