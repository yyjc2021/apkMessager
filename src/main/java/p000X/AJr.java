package p000X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.replacement.event.CtaClickEvent;
import com.facebook.xapp.messaging.feature.threadpreview.params.ThreadPreviewParams;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.google.common.base.Preconditions;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes5.dex */
public final class AJr implements InterfaceC164527mK {
    public HashSet A00;
    public boolean A01;
    public final Fragment A02;
    public final FbUserSession A03;
    public final ThreadKey A04;
    public final HeterogeneousMap A05;
    public final String A06;

    public AJr(C27308CsO c27308CsO) {
        Fragment fragment = c27308CsO.A00;
        Preconditions.checkNotNull(fragment);
        this.A02 = fragment;
        ThreadKey threadKey = c27308CsO.A02;
        Preconditions.checkNotNull(threadKey);
        this.A04 = threadKey;
        HeterogeneousMap heterogeneousMap = c27308CsO.A03;
        Preconditions.checkNotNull(heterogeneousMap);
        this.A05 = heterogeneousMap;
        FbUserSession fbUserSession = c27308CsO.A01;
        Preconditions.checkNotNull(fbUserSession);
        this.A03 = fbUserSession;
        String str = c27308CsO.A04;
        Preconditions.checkNotNull(str);
        this.A06 = str;
        this.A00 = null;
    }

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A00;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSetA0y = AnonymousClass001.A0y(new Class[]{CtaClickEvent.class});
        this.A00 = hashSetA0y;
        return hashSetA0y;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "PublicChannelsThreadPreviewHandlerPlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        String str;
        Pj8 pj8;
        String str2;
        Pj8 pj82;
        if (composerEvent instanceof CtaClickEvent) {
            if (!this.A01) {
                this.A01 = true;
            }
            CtaClickEvent ctaClickEvent = (CtaClickEvent) composerEvent;
            FbUserSession fbUserSession = this.A03;
            ThreadKey threadKey = this.A04;
            HeterogeneousMap heterogeneousMap = this.A05;
            String str3 = this.A06;
            LifecycleOwner lifecycleOwner = this.A02;
            C24750yX.A0G(ctaClickEvent, 0);
            C24750yX.A0G(c137236bs, 1);
            AbstractC93764aE.A0k(2, fbUserSession, threadKey, heterogeneousMap);
            C24750yX.A0G(lifecycleOwner, 6);
            int iOrdinal = ctaClickEvent.A00.AX7().ordinal();
            if (iOrdinal == 87) {
                Context context = c137236bs.A00;
                C208689vq c208689vq = (C208689vq) C272118f.A01(66488);
                ((C179708cY) C273418w.A0D(c208689vq.A00)).A05(threadKey);
                c208689vq.A00(threadKey, "attempt_to_join_channel_started");
                C273418w c273418wA00 = C273518x.A00(147468);
                ThreadPreviewParams threadPreviewParams = (ThreadPreviewParams) heterogeneousMap.A00(ThreadPreviewParams.A04);
                if (threadPreviewParams == null || (pj8 = threadPreviewParams.A01) == null || (str = pj8.mValue) == null) {
                    str = Pj8.A0t.mValue;
                    C24750yX.A0C(str);
                }
                C22369AkV c22369AkV = C22369AkV.A00;
                long j = threadKey.A04;
                c22369AkV.A0B(j, str, str3);
                C52750Psl c52750Psl = (C52750Psl) C1C7.A02(null, fbUserSession, 147590);
                c52750Psl.A00(threadKey, C6FS.A14.actionName);
                ((SJ0) C1C7.A02(null, fbUserSession, 68617)).A01(null, new C49661Nsv(context, lifecycleOwner, fbUserSession, c273418wA00, threadKey, c208689vq, c52750Psl, str, 0), str, j);
                return;
            }
            if (iOrdinal == 88) {
                C208689vq c208689vq2 = (C208689vq) C272118f.A01(66488);
                ((C179708cY) C273418w.A0D(c208689vq2.A00)).A06(threadKey, "attempt_to_decline_invite_started");
                ThreadPreviewParams threadPreviewParams2 = (ThreadPreviewParams) heterogeneousMap.A00(ThreadPreviewParams.A04);
                if (threadPreviewParams2 == null || (pj82 = threadPreviewParams2.A01) == null || (str2 = pj82.mValue) == null) {
                    str2 = Pj8.A0t.mValue;
                    C24750yX.A0C(str2);
                }
                C22369AkV c22369AkV2 = C22369AkV.A00;
                long j2 = threadKey.A04;
                c22369AkV2.A09(j2, str2);
                C21069A1b.A00.A00(fbUserSession, str2);
                ((SJ0) C1C7.A02(null, fbUserSession, 68617)).A02(new C187678sK(c208689vq2, threadKey, 12), Long.valueOf(j2), null, str2, C0RG.A0C.intValue() != 0 ? 3 : 1);
                if (lifecycleOwner instanceof InterfaceC89624Gb) {
                    ((InterfaceC89624Gb) lifecycleOwner).Cpe();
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
