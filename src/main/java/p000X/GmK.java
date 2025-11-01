package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.highlightstab.moments.HighlightsMomentData;
import com.facebook.messaging.media.send.MediaMessageFactory;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.composer.MontageComposerActivity;
import com.facebook.messaging.montage.composer.MontageComposerFragment;
import com.facebook.messaging.montage.composer.model.MontageComposerFragmentParams;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.sharing.ShareLauncherActivity;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.stickers.model.Sticker;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes7.dex */
public final class GmK implements InterfaceC44588Kz8 {
    public boolean A00;
    public boolean A01;
    public final /* synthetic */ MontageComposerActivity A02;

    /* JADX WARN: Removed duplicated region for block: B:6:0x000c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public GmK(MontageComposerActivity montageComposerActivity, MontageComposerFragmentParams montageComposerFragmentParams, boolean z) {
        boolean z2;
        this.A02 = montageComposerActivity;
        if (!z) {
            z2 = montageComposerFragmentParams.A0Z;
        }
        this.A01 = z2;
        this.A00 = montageComposerFragmentParams.A0Y;
    }

    private Intent A00() {
        Intent intentA03;
        Long l;
        if (this.A01) {
            MontageComposerActivity montageComposerActivity = this.A02;
            intentA03 = C18N.A0E(montageComposerActivity, ShareLauncherActivity.class);
            C6HV c6hv = montageComposerActivity.A08.A0E;
            intentA03.putExtra("montage_composer_entry_point", c6hv != null ? c6hv.toString() : C6HV.A1A);
        } else {
            intentA03 = AbstractC76803hP.A03();
        }
        HighlightsMomentData highlightsMomentData = this.A02.A08.A01;
        if (highlightsMomentData != null && (l = highlightsMomentData.A0I) != null) {
            intentA03.putExtra("suggested_recipients", l.toString());
        }
        return intentA03;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A01(Intent intent) {
        boolean z;
        if (!this.A00 || !this.A01) {
            boolean z2 = this.A01;
            MontageComposerActivity montageComposerActivity = this.A02;
            if (z2) {
                AbstractC10200Or.A09(montageComposerActivity, intent);
                return;
            } else {
                montageComposerActivity.setResult(-1, intent);
                A02(this);
                return;
            }
        }
        MontageComposerActivity montageComposerActivity2 = this.A02;
        MontageComposerFragment montageComposerFragment = montageComposerActivity2.A05;
        if (montageComposerFragment != null) {
            z = C6HV.A04.equals(montageComposerFragment.A0A);
        }
        if (z) {
            intent.putExtra("extra_should_bcf_return_result", true);
            intent.putExtra("extra_should_bcf_skip_navigation_after_share", true);
        }
        AbstractC10200Or.A06(montageComposerActivity2, intent, 1);
    }

    public static void A02(GmK gmK) {
        MontageComposerActivity montageComposerActivity = gmK.A02;
        MontageComposerActivity.A1D(montageComposerActivity);
        montageComposerActivity.finish();
        C0M4 c0m4 = montageComposerActivity.A02;
        if (c0m4 == null || montageComposerActivity.A00 == null) {
            return;
        }
        ((C34354GJp) c0m4.get()).A00(montageComposerActivity, montageComposerActivity.A00);
    }

    @Override // p000X.InterfaceC44588Kz8
    public void C1A() {
        MontageComposerActivity.A1B(this.A02);
    }

    @Override // p000X.InterfaceC44588Kz8
    public void CFp(Bundle bundle, Message message, NavigationTrigger navigationTrigger) {
        C32861FdZ c32861FdZ;
        FbUserSession fbUserSession;
        Intent intentA00;
        String string;
        C32781Fbd c32781Fbd;
        Preconditions.checkNotNull(message);
        C6HV c6hv = C6HV.A0U;
        MontageComposerActivity montageComposerActivity = this.A02;
        MontageComposerFragmentParams montageComposerFragmentParams = montageComposerActivity.A08;
        if (!c6hv.equals(montageComposerFragmentParams.A0E) || !montageComposerFragmentParams.A0W || (c32781Fbd = montageComposerActivity.A07) == null) {
            if (montageComposerFragmentParams.A0V && (c32861FdZ = montageComposerActivity.A06) != null && (fbUserSession = montageComposerActivity.A00) != null) {
                c32861FdZ.A00(fbUserSession, message);
            }
            intentA00 = A00();
            intentA00.putExtra("ShareType", "ShareType.montage").putExtra("message", message).putExtra("trigger2", navigationTrigger).putExtras(bundle);
            string = bundle.getString("STANDALONE_PICKER_TEXT_CONTENT");
            if (string != null && !string.trim().isEmpty()) {
                intentA00.putExtra("STANDALONE_PICKER_TEXT_CONTENT", string);
            }
            A01(intentA00);
        }
        FbUserSession fbUserSession2 = montageComposerActivity.A00;
        Preconditions.checkNotNull(fbUserSession2);
        if (!C0DB.A01(message.A18)) {
            C32889Fe3 c32889Fe3 = (C32889Fe3) c32781Fbd.A02.get();
            MontageComposerFragmentParams montageComposerFragmentParams2 = c32781Fbd.A05;
            Message messageA00 = c32889Fe3.A00(fbUserSession2, message, montageComposerFragmentParams2.A05, montageComposerFragmentParams2.A0R);
            C1E6.A0C(c32781Fbd.A04, EDM.A00(c32781Fbd, 40), ((C5QQ) C1C7.A04(fbUserSession2, 49653)).A0O(C5QV.A0w, messageA00, NavigationTrigger.A03("montage_reply"), "messenger_montage_viewer"));
            ThreadKey threadKey = messageA00.A0V;
            if (threadKey != null) {
                C1E6.A0C(c32781Fbd.A04, EDM.A00(c32781Fbd, 41), ((C30299EHe) AbstractC272018e.A07(c32781Fbd.A00, 66697)).A01(AbstractC93744aC.A0P(threadKey.A02)));
            }
        }
        HashMap mapA03 = GR0.A03(bundle);
        mapA03.put("sent_to_montage", Boolean.toString(false));
        ThreadKey threadKey2 = montageComposerActivity.A08.A05;
        if (threadKey2 != null) {
            mapA03.put("recipient_ids", C18O.A0g(threadKey2));
        }
        ((C1079354x) montageComposerActivity.A0F.get()).A03(message, montageComposerActivity.A09, mapA03);
        intentA00 = A00();
        intentA00.putExtra("ShareType", "ShareType.montage").putExtra("message", message).putExtra("trigger2", navigationTrigger).putExtras(bundle);
        string = bundle.getString("STANDALONE_PICKER_TEXT_CONTENT");
        if (string != null) {
            intentA00.putExtra("STANDALONE_PICKER_TEXT_CONTENT", string);
        }
        A01(intentA00);
    }

    @Override // p000X.InterfaceC44588Kz8
    public void CGI(List list) {
        Intent intentPutParcelableArrayListExtra = A00().putParcelableArrayListExtra("extra_media_items", AnonymousClass001.A0v(list));
        intentPutParcelableArrayListExtra.putExtra("montage_composition_end_trigger", "ShareType.montage_composition_end_trigger_route");
        this.A02.setResult(-1, intentPutParcelableArrayListExtra);
        A02(this);
    }

    @Override // p000X.InterfaceC44588Kz8
    public void CGJ(List list) throws CP4 {
        MontageComposerActivity montageComposerActivity = this.A02;
        MontageComposerFragmentParams montageComposerFragmentParams = montageComposerActivity.A08;
        if (!montageComposerFragmentParams.A0V || montageComposerFragmentParams.A06 == null || montageComposerActivity.A03 == null || !C18N.A1X(C81463qK.A00((C81463qK) montageComposerActivity.A0E.get()), 36315198323172927L)) {
            Preconditions.checkArgument(!list.isEmpty());
            A01(A00().putParcelableArrayListExtra("extra_media_items", AnonymousClass001.A0v(list)));
            return;
        }
        Context baseContext = montageComposerActivity.getBaseContext();
        MediaMessageFactory mediaMessageFactory = (MediaMessageFactory) montageComposerActivity.A03.get();
        FbUserSession fbUserSession = montageComposerActivity.A00;
        Preconditions.checkNotNull(fbUserSession);
        C5QV c5qv = C5QV.A0L;
        ImmutableMap immutableMap = RegularImmutableMap.A03;
        ThreadKey threadKey = montageComposerActivity.A08.A05;
        C5TE c5te = (C5TE) montageComposerActivity.A0H.get();
        FbUserSession fbUserSession2 = montageComposerActivity.A00;
        Preconditions.checkNotNull(fbUserSession2);
        Capabilities capabilitiesA02 = c5te.A02(baseContext, fbUserSession2, montageComposerActivity.A08.A06, null, null);
        MontageComposerFragmentParams montageComposerFragmentParams2 = montageComposerActivity.A08;
        String str = montageComposerFragmentParams2.A0R;
        ThreadSummary threadSummary = montageComposerFragmentParams2.A06;
        C24750yX.A0G(fbUserSession, 0);
        AbstractC165637oT.A11(1, baseContext, list, immutableMap);
        C24750yX.A0G(capabilitiesA02, 7);
        C2AH c2ahA00 = MediaMessageFactory.A00(baseContext, fbUserSession, c5qv, mediaMessageFactory, threadKey, threadSummary, null, capabilitiesA02, immutableMap, immutableMap, str, null, list, 1);
        C273418w.A0J(mediaMessageFactory.A0I, new EGA(9, c5qv, mediaMessageFactory, fbUserSession), c2ahA00);
        C1E6.A0C(montageComposerActivity.A0I, EDM.A00(this, 38), c2ahA00);
    }

    @Override // p000X.InterfaceC44588Kz8
    public void CR9(Bundle bundle, Message message, MediaResource mediaResource) {
        Preconditions.checkNotNull(message);
        Intent intentA00 = A00();
        intentA00.putExtra("ShareType", "ShareType.montage").putExtra("message", message).putExtras(bundle);
        if (mediaResource != null) {
            intentA00.putExtra("ShareType.montage_original_media_resource", mediaResource);
        }
        A01(intentA00);
    }

    @Override // p000X.InterfaceC44588Kz8
    public void CWl(Sticker sticker) {
        MontageComposerActivity montageComposerActivity = this.A02;
        if (montageComposerActivity.A08.A0W) {
            ((C0NX) AbstractC272018e.A05(66216)).ACl("wtf_send_custom_as_activity_in_chathead", 868548609);
            return;
        }
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("sticker", sticker);
        Intent intentA03 = AbstractC76803hP.A03();
        intentA03.putExtra(AbstractC93724aA.A00(1141), bundleA0G);
        montageComposerActivity.setResult(-1, intentA03);
        A02(this);
    }
}
