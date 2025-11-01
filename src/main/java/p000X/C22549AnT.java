package p000X;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.fbavatar.config.AvatarConfigRepository;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.contactstab.FriendsTabFragment;
import com.facebook.messaging.encryptedbackups.hsm.reminderv2.entrypoints.PinReminderBottomSheetFragment;
import com.facebook.messaging.highlightstab.model.HighlightsFeedContent;
import com.facebook.messaging.lockchat.AuthLockChatActivity;
import com.facebook.messaging.media.resharehub.model.ReshareHubTabModel;
import com.facebook.messaging.memories.model.MemoryViewModel;
import com.facebook.messaging.memories.viewer.MemoryPostSendViewerFragment;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessageRepliedTo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.viewer.MontageViewerIntenHandler;
import com.facebook.messaging.montage.viewer.animation.MontageViewerReactionsComposerEmojiView;
import com.facebook.messaging.nativepagereply.savedreplies.keyboard.model.SavedRepliesKeyboardOpenParams;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.service.model.ModifyThreadParams;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.p116ui.emoji.model.Emoji;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.secure.secrettypes.SecretString;
import com.facebook.stickers.model.Sticker;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.avatar.quickreactions.event.AvatarHotLikeButtonEvent;
import com.facebook.xapp.messaging.composer.avatar.quickreactions.event.AvatarHotLikeRetryEvent;
import com.facebook.xapp.messaging.composer.avatar.quickreactions.event.AvatarHotLikeSendEvent;
import com.facebook.xapp.messaging.composer.avatar.quickreactions.event.AvatarUpdatedEvent;
import com.facebook.xapp.messaging.composer.backpress.event.BackPressEvent;
import com.facebook.xapp.messaging.composer.bump.event.SendBumpEvent;
import com.facebook.xapp.messaging.composer.datasource.event.DataSourceComposerEvent;
import com.facebook.xapp.messaging.composer.edit.event.CancelMessageEditEvent;
import com.facebook.xapp.messaging.composer.edit.event.ExitMessageEditEvent;
import com.facebook.xapp.messaging.composer.edit.event.SendEditedMessageEvent;
import com.facebook.xapp.messaging.composer.edit.event.SetMessageEditEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.gallery.logging.event.GalleryViewOnceSelectLoggingEvent;
import com.facebook.xapp.messaging.composer.gallery.logging.event.GalleryViewOnceUnselectLoggingEvent;
import com.facebook.xapp.messaging.composer.text.event.FocusTextEvent;
import com.facebook.xapp.messaging.composer.text.event.TextChangedEventInternal;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.util.concurrent.ListenableFuture;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.lang.ref.WeakReference;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeoutException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.AnT */
/* loaded from: classes6.dex */
public final class C22549AnT extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f961$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22549AnT(C273418w c273418w, C273418w c273418w2, AbstractC22421AlL abstractC22421AlL, int i) {
        super(1);
        this.f961$t = i;
        this.A02 = abstractC22421AlL;
        if (38 - i != 0) {
            this.A01 = c273418w;
            this.A00 = c273418w2;
        } else {
            this.A00 = c273418w;
            this.A01 = c273418w2;
        }
    }

    public static Object A00(Object obj, C22549AnT c22549AnT) {
        C2H9 c2h9A0g;
        C2H9 c2h9A0g2;
        C26T c26tA0Q;
        String str;
        C2H4 c2h4 = (C2H4) obj;
        C24750yX.A0G(c2h4, 0);
        C25204BsG c25204BsG = (C25204BsG) c22549AnT.A02;
        FbUserSession fbUserSession = c25204BsG.A02;
        Object obj2 = c22549AnT.A00;
        C57162hE c57162hE = (C57162hE) c22549AnT.A01;
        int i = c25204BsG.A01;
        String strA08 = AbstractC480029j.A08(c2h4, i);
        C41681s6 c41681s6 = c2h4.A00;
        C2HE c2heA0i = AbstractC22359AkK.A0i(c41681s6, strA08, false);
        AbstractC22357AkI.A1O(c2heA0i);
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        AbstractC165617oR.A1F(c2heA0i, enumC45451zD);
        MigColorScheme migColorScheme = c25204BsG.A05;
        c2heA0i.A2p(migColorScheme);
        c2heA0i.A2L(strA08);
        AbstractC93744aC.A1H(c2h4, c2heA0i);
        Integer num = c25204BsG.A06;
        if (num != null) {
            C2HE c2heA0o = AbstractC165607oQ.A0o(c41681s6, false);
            AbstractC22358AkJ.A1P(c2heA0o, AbstractC22362AkN.A0x(c41681s6.A0C, c2h4, num.intValue()));
            c2heA0o.A2Q();
            AbstractC165617oR.A1G(c2heA0o, enumC45451zD);
            c2h9A0g = AbstractC22353AkE.A0g(migColorScheme, c2heA0o);
        } else {
            c2h9A0g = null;
        }
        c2h4.A00(c2h9A0g);
        String strA05 = C25204BsG.A05(c25204BsG);
        C24071BZs c24071BZsA05 = C25487BxP.A05(c41681s6);
        c24071BZsA05.A2P(fbUserSession);
        c24071BZsA05.A1o(C28u.STRETCH);
        c24071BZsA05.A1m(c57162hE);
        c24071BZsA05.A27("HsmPinSetupComponent-pinInput");
        c24071BZsA05.A2Q(migColorScheme);
        c24071BZsA05.A01.A03 = 6;
        boolean z = c25204BsG.A0B;
        c24071BZsA05.A2M(!z);
        C25487BxP c25487BxP = c24071BZsA05.A01;
        c25487BxP.A00 = 6;
        c25487BxP.A0D = true;
        AbstractC22353AkE.A1H(c24071BZsA05, c2h4, i);
        c24071BZsA05.A01.A05 = AbstractC165607oQ.A0b(C29966E3h.A00(c25204BsG, 5));
        c24071BZsA05.A01.A06 = AbstractC165607oQ.A0b(new C29970E3l(29, obj2, c25204BsG));
        AbstractC165617oR.A1F(c24071BZsA05, enumC45451zD);
        if (c25204BsG.A0C) {
            AbstractC22355AkG.A1H(c24071BZsA05, new C29970E3l(28, c57162hE, c2h4));
        }
        C29Y c29y = C29X.A02;
        Integer num2 = C0RG.A01;
        C26T c26tA0Y = AbstractC165607oQ.A0Y(c24071BZsA05.A2N(), c41681s6, AbstractC165627oS.A0V(c41681s6), AbstractC22360AkL.A0W(C61692qy.A01(null, num2, true, 2), C29966E3h.A00(c25204BsG, 4), 2));
        AbstractC138016dJ.A01(c26tA0Y, strA05);
        c2h4.A00(c26tA0Y);
        if (!c25204BsG.A09 || (str = c25204BsG.A08) == null) {
            c2h9A0g2 = null;
        } else {
            C2HE c2heA0i2 = AbstractC22359AkK.A0i(c41681s6, str, false);
            c2heA0i2.A2Z();
            c2heA0i2.A2n(C29V.A06);
            c2heA0i2.A2Q();
            AbstractC165617oR.A1F(c2heA0i2, enumC45451zD);
            c2h9A0g2 = AbstractC22353AkE.A0g(migColorScheme, c2heA0i2);
        }
        c2h4.A00(c2h9A0g2);
        if (z) {
            C29X c29xA0O = AbstractC22361AkM.A0O(null, num2, 1);
            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
            C22876At8 c22876At8A05 = C22877At9.A05(c2h4A0V.A00);
            c22876At8A05.A27("HsmPinSetupComponent-loadingProgress");
            c22876At8A05.A2A("HsmPinSetupComponent-loadingProgress");
            c22876At8A05.A2L("HsmPinSetupComponent-loadingProgress");
            c22876At8A05.A2Q(migColorScheme);
            AbstractC165617oR.A1F(c22876At8A05, enumC45451zD);
            C22876At8.A06(c2h4A0V, c22876At8A05);
            c26tA0Q = C2H5.A08(c41681s6, c2h4A0V, c29xA0O);
        } else {
            c26tA0Q = C2H5.A0Q(c41681s6, C61682qx.A00(AbstractC22363AkO.A0I(AbstractC165637oT.A0Q(null, C0RG.A00, migColorScheme.BHB(), 2), enumC45451zD, 0), C0RG.A0u, 0, C2H6.A03(C18O.A05(enumC45451zD), 2)));
        }
        c2h4.A00(c26tA0Q);
        return C0Es.A00;
    }

    public static Object A01(Object obj, C22549AnT c22549AnT) {
        C2H4 c2h4 = (C2H4) obj;
        C24750yX.A0G(c2h4, 0);
        C24809Blm c24809Blm = (C24809Blm) c22549AnT.A02;
        FbUserSession fbUserSession = c24809Blm.A03;
        Object obj2 = c22549AnT.A00;
        C57162hE c57162hE = (C57162hE) c22549AnT.A01;
        C41681s6 c41681s6 = c2h4.A00;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        MigColorScheme migColorScheme = c24809Blm.A05;
        String strA08 = AbstractC480029j.A08(c2h4A0V, c24809Blm.A02);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2HE c2heA0i = AbstractC22359AkK.A0i(c41681s62, strA08, false);
        AbstractC22357AkI.A1O(c2heA0i);
        AbstractC165617oR.A1G(c2heA0i, EnumC45451zD.A05);
        EnumC45451zD enumC45451zD = EnumC45451zD.A04;
        AbstractC93744aC.A1E(c2heA0i, enumC45451zD);
        AbstractC22358AkJ.A1H(c2h4A0V, migColorScheme, c2heA0i);
        int i = c24809Blm.A00;
        C2HE c2heA0o = AbstractC165607oQ.A0o(c41681s62, false);
        AbstractC165607oQ.A1S(c2heA0o, c2h4A0V, i);
        c2heA0o.A2c();
        c2heA0o.A2V();
        c2heA0o.A2Q();
        AbstractC165617oR.A1H(c2heA0o, enumC45451zD);
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A03;
        AbstractC165617oR.A1G(c2heA0o, enumC45451zD2);
        AbstractC22358AkJ.A1H(c2h4A0V, migColorScheme, c2heA0o);
        AbstractC22353AkE.A1I(c41681s6, c2h4A0V, c2h4);
        MigColorScheme migColorScheme2 = c24809Blm.A05;
        String str = c24809Blm.A06;
        C24071BZs c24071BZsA05 = C25487BxP.A05(c41681s6);
        c24071BZsA05.A2P(fbUserSession);
        c24071BZsA05.A1o(C28u.STRETCH);
        c24071BZsA05.A01.A0F = true;
        c24071BZsA05.A2M(!c24809Blm.A08);
        c24071BZsA05.A27("HsmPinSetupComponent-pinInput");
        c24071BZsA05.A1m(c57162hE);
        AbstractC165617oR.A1F(c24071BZsA05, enumC45451zD2);
        C24071BZs.A07(c24071BZsA05, migColorScheme2);
        C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(new C22732Aqe(49, c2h4, c24809Blm, obj2));
        C25487BxP c25487BxP = c24071BZsA05.A01;
        c25487BxP.A06 = c49332FjA0b;
        if (str != null) {
            c25487BxP.A0B = str;
        }
        C24071BZs.A06(c2h4, c24071BZsA05, 0);
        boolean z = c24809Blm.A08;
        C29Y c29y = C29X.A02;
        C29X c29xA0I = AbstractC22361AkM.A0I(null);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
        if (z) {
            C22876At8 c22876At8A05 = C22877At9.A05(c2h4A0V2.A00);
            c22876At8A05.A2Q(migColorScheme2);
            AbstractC165617oR.A1F(c22876At8A05, enumC45451zD2);
            AbstractC22353AkE.A1H(c22876At8A05, c2h4A0V2, 2132030527);
            C22876At8.A06(c2h4A0V2, c22876At8A05);
        }
        c2h4.A00(C2H5.A08(c41681s6, c2h4A0V2, c29xA0I));
        return C0Es.A00;
    }

    public static Object A02(Object obj, C22549AnT c22549AnT) {
        C2H4 c2h4 = (C2H4) obj;
        C24750yX.A0G(c2h4, 0);
        C24728BkT c24728BkT = (C24728BkT) c22549AnT.A02;
        FbUserSession fbUserSession = c24728BkT.A01;
        Object obj2 = c22549AnT.A00;
        C57162hE c57162hE = (C57162hE) c22549AnT.A01;
        C41681s6 c41681s6 = c2h4.A00;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        MigColorScheme migColorScheme = c24728BkT.A04;
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132022314);
        C2HE c2heA0i = AbstractC22359AkK.A0i(c2h4A0V.A00, strA08, false);
        c2heA0i.A2L(strA08);
        AbstractC22357AkI.A1O(c2heA0i);
        AbstractC165617oR.A1G(c2heA0i, EnumC45451zD.A05);
        AbstractC93744aC.A1E(c2heA0i, EnumC45451zD.A04);
        AbstractC22358AkJ.A1H(c2h4A0V, migColorScheme, c2heA0i);
        AbstractC22353AkE.A1I(c41681s6, c2h4A0V, c2h4);
        MigColorScheme migColorScheme2 = c24728BkT.A04;
        String strA082 = AbstractC480029j.A08(c2h4, 2132022314);
        String str = c24728BkT.A05;
        C24071BZs c24071BZsA05 = C25487BxP.A05(c41681s6);
        c24071BZsA05.A2P(fbUserSession);
        c24071BZsA05.A1o(C28u.STRETCH);
        c24071BZsA05.A01.A0F = true;
        c24071BZsA05.A2M(!c24728BkT.A06);
        c24071BZsA05.A1m(c57162hE);
        c24071BZsA05.A27("HsmPinSetupComponent-pinInput");
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        AbstractC165617oR.A1F(c24071BZsA05, enumC45451zD);
        C24071BZs.A07(c24071BZsA05, migColorScheme2);
        c24071BZsA05.A2L(strA082);
        C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(new C29970E3l(26, obj2, c24728BkT));
        C25487BxP c25487BxP = c24071BZsA05.A01;
        c25487BxP.A06 = c49332FjA0b;
        if (str != null) {
            c25487BxP.A0B = str;
        }
        C24071BZs.A06(c2h4, c24071BZsA05, c24728BkT.A00);
        boolean z = c24728BkT.A06;
        C29Y c29y = C29X.A02;
        C29X c29xA0I = AbstractC22361AkM.A0I(null);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
        if (z) {
            C22876At8 c22876At8A05 = C22877At9.A05(c2h4A0V2.A00);
            c22876At8A05.A2Q(migColorScheme2);
            AbstractC165617oR.A1F(c22876At8A05, enumC45451zD);
            C22876At8.A06(c2h4A0V2, c22876At8A05);
        }
        c2h4.A00(C2H5.A08(c41681s6, c2h4A0V2, c29xA0I));
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A03(Object obj, C22549AnT c22549AnT) {
        ThreadKey threadKey = (ThreadKey) obj;
        C24750yX.A0G(threadKey, 0);
        FbUserSession fbUserSession = (FbUserSession) c22549AnT.A00;
        C141006ie c141006ie = new C141006ie();
        c141006ie.A08 = threadKey;
        c141006ie.A02(EnumC28021Bz.A1L);
        c141006ie.A09 = new NavigationTrigger(C51R.A9L, null, "inbox_pymk", "inbox_pymk", null, null, null, null, null, false);
        c141006ie.A0k = true;
        ThreadViewParams threadViewParams = new ThreadViewParams(c141006ie);
        ThreadKey threadKey2 = threadViewParams.A08;
        if (threadKey2 != null) {
            C27809D5j c27809D5j = (C27809D5j) c22549AnT.A02;
            C273418w.A0G(c27809D5j.A05);
            if (C140996id.A02(fbUserSession)) {
                ((C140996id) C273418w.A0D(c27809D5j.A05)).A03(c27809D5j.A00, fbUserSession, threadKey2, C22496Ama.A00(threadViewParams, c27809D5j, c22549AnT.A01, 15), HJS.A00);
            } else {
                C273418w.A0E(((C27809D5j) c22549AnT.A02).A06).execute(new RunnableC28725Dfm((InterfaceC88804Cb) c22549AnT.A01, threadViewParams));
            }
        }
        return C0Es.A00;
    }

    public static Object A04(Object obj, C22549AnT c22549AnT) {
        MediaResource mediaResource = (MediaResource) obj;
        C24750yX.A0G(mediaResource, 0);
        ModifyThreadParams modifyThreadParams = new ModifyThreadParams(((ThreadSummary) c22549AnT.A01).A0i, null, null, mediaResource, null, null, true, false, false, true);
        String strA0i = C18P.A0i();
        C32899FeL c32899FeL = (C32899FeL) AbstractC165617oR.A0o(c22549AnT.A00);
        JX5 jx5 = (JX5) c22549AnT.A02;
        c32899FeL.A00(((GDQ) C273418w.A0D(jx5.A04)).A01(JX5.A00(jx5), 2132034160), new C28094DLo(1), modifyThreadParams, strA0i);
        return C0Es.A00;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:387:0x05a5  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x05b2  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x05da  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x05dc  */
    /* JADX WARN: Removed duplicated region for block: B:418:0x064f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A05(Object obj, C22549AnT c22549AnT, int i) throws NumberFormatException {
        String str;
        SecretString secretStringA0F;
        Function1 function1;
        Object objA0r;
        String string;
        String strA0r;
        BRD brd;
        C0WC c0wc;
        Object value;
        CJV cjv;
        boolean z;
        boolean z2;
        boolean z3;
        List list;
        List list2;
        CharSequence charSequence;
        String str2;
        boolean z4;
        String string2;
        Photo photoA08;
        String str3;
        Long lA0g;
        Number number;
        ThreadKey threadKeyA01;
        C2M9 c2m9;
        String str4;
        GalleryViewOnceUnselectLoggingEvent galleryViewOnceUnselectLoggingEvent;
        switch (i) {
            case 20:
                C4b5 c4b5 = (C4b5) obj;
                C24750yX.A0G(c4b5, 0);
                C2JG c2jg = (C2JG) c22549AnT.A01;
                boolean zA1Y = AbstractC165627oS.A1Y(c2jg);
                boolean z5 = !zA1Y;
                AbstractC22355AkG.A1P(c2jg, z5);
                C25131Bqy c25131Bqy = (C25131Bqy) c22549AnT.A02;
                View viewA00 = c4b5.A00();
                CT3 ct3 = c25131Bqy.A07;
                C52052Sj eventTrigger = C1GB.getEventTrigger(ct3.A00, 1788872286, ct3.A01);
                if (eventTrigger != null) {
                    C27069CoM c27069CoM = new C27069CoM();
                    c27069CoM.A00 = z5;
                    AbstractC22352AkD.A1J(eventTrigger, c27069CoM);
                }
                D4C.A00.A00(c25131Bqy.A05.A00, viewA00, c25131Bqy.A00, c25131Bqy.A01, c25131Bqy.A0B, z5);
                int size = c25131Bqy.A0A.A03().size();
                if (zA1Y) {
                    GalleryViewOnceUnselectLoggingEvent galleryViewOnceUnselectLoggingEvent2 = new GalleryViewOnceUnselectLoggingEvent();
                    galleryViewOnceUnselectLoggingEvent2.A00 = size;
                    galleryViewOnceUnselectLoggingEvent = galleryViewOnceUnselectLoggingEvent2;
                } else {
                    GalleryViewOnceSelectLoggingEvent galleryViewOnceSelectLoggingEvent = new GalleryViewOnceSelectLoggingEvent();
                    galleryViewOnceSelectLoggingEvent.A00 = size;
                    galleryViewOnceUnselectLoggingEvent = galleryViewOnceSelectLoggingEvent;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC167517se.A02(c25131Bqy.A05, galleryViewOnceUnselectLoggingEvent);
                return C0Es.A00;
            case 21:
                ((C45611zV) c22549AnT.A00).A0C(AbstractC22353AkE.A0B(c22549AnT.A01), AbstractC93734aB.A0G(StringFormatUtil.formatStrLocaleSafe(AbstractC10760Rg.A0Z(C33651cP.A1C, "fb_shorts/viewer"))), null, ((C31891EvI) c22549AnT.A02).A00, C0RG.A0H);
                return C0Es.A00;
            case 22:
                C2JG c2jg2 = (C2JG) c22549AnT.A00;
                ReshareHubTabModel reshareHubTabModel = (ReshareHubTabModel) c22549AnT.A01;
                FLJ flj = reshareHubTabModel.A03;
                C24750yX.A0C(flj);
                c2jg2.A03(flj);
                Iterator it = ((C24504Bgr) c22549AnT.A02).A01.A00.iterator();
                while (it.hasNext()) {
                    C23366B5m c23366B5m = (C23366B5m) it.next();
                    InterfaceC44599KzJ interfaceC44599KzJ = c23366B5m.A00;
                    if (interfaceC44599KzJ != null) {
                        interfaceC44599KzJ.D5a(AbstractC93744aC.A0k(AbstractC93744aC.A05(c23366B5m), reshareHubTabModel.A01));
                    }
                    c23366B5m.A01 = reshareHubTabModel;
                    C23366B5m.A01(c23366B5m);
                }
                return C0Es.A00;
            case 23:
                MediaResource mediaResource = (MediaResource) c22549AnT.A01;
                if (!C183888l0.A01(mediaResource)) {
                    return C1FJ.A01;
                }
                C117455fa c117455fa = (C117455fa) c22549AnT.A02;
                C117275fI c117275fIA01 = C117455fa.A01(c117455fa);
                FbUserSession fbUserSession = (FbUserSession) c22549AnT.A00;
                c117275fIA01.A08(fbUserSession, mediaResource, C0RG.A0C, C0RG.A00);
                return C117455fa.A01(c117455fa).A04(fbUserSession, mediaResource);
            case 24:
                MemoryViewModel memoryViewModel = (MemoryViewModel) obj;
                C24750yX.A0G(memoryViewModel, 0);
                MemoryPostSendViewerFragment memoryPostSendViewerFragment = (MemoryPostSendViewerFragment) c22549AnT.A02;
                if (!memoryViewModel.equals(memoryPostSendViewerFragment.A06)) {
                    memoryPostSendViewerFragment.A06 = memoryViewModel;
                    int i2 = memoryViewModel.A03;
                    int i3 = EnumC198219Yb.A02.modeId;
                    Object obj2 = c22549AnT.A01;
                    if (i2 == i3) {
                        C27363CtS c27363CtS = (C27363CtS) AbstractC272018e.A05(82671);
                        if (memoryPostSendViewerFragment.A00 == null) {
                            str4 = "fbUserSession";
                            C24750yX.A0O(str4);
                            throw C0RU.createAndThrow();
                        }
                        memoryPostSendViewerFragment.requireContext();
                        DGL.A00(memoryPostSendViewerFragment, c27363CtS.A01, C22383Akj.A0B(obj2, memoryPostSendViewerFragment, 44), 86);
                    } else {
                        AbstractC22352AkD.A1R(obj2);
                    }
                }
                return C0Es.A00;
            case 25:
                C24507Bgu c24507Bgu = (C24507Bgu) c22549AnT.A02;
                C41681s6 c41681s6A0R = AbstractC22353AkE.A0R(c22549AnT.A01);
                C57162hE c57162hE = (C57162hE) c22549AnT.A00;
                AbstractC1072652a.A01(c24507Bgu.A01);
                CharSequence charSequenceA08 = C169037vG.A08(c41681s6A0R, c57162hE);
                if (charSequenceA08 != null) {
                    String strA0r2 = AbstractC93744aC.A0r(charSequenceA08.toString());
                    if (!AbstractC18130li.A0Q(strA0r2)) {
                        D9D d9d = c24507Bgu.A03;
                        FbUserSession fbUserSession2 = c24507Bgu.A00;
                        MemoryViewModel memoryViewModel2 = c24507Bgu.A02;
                        boolean zA0Q = C24750yX.A0Q(0, fbUserSession2, memoryViewModel2);
                        C24750yX.A0G(strA0r2, 2);
                        C26926Clp c26926Clp = (C26926Clp) AbstractC272018e.A05(82672);
                        View view = d9d.A01;
                        if (view == null) {
                            str4 = "view";
                            C24750yX.A0O(str4);
                            throw C0RU.createAndThrow();
                        }
                        Context contextA0B = AbstractC93734aB.A0B(view);
                        C29680DwZ c29680DwZ = new C29680DwZ(d9d, 47);
                        A6P a6p = (A6P) C28231Dh.A01(contextA0B, 69572);
                        C5QQ c5qq = (C5QQ) C1C7.A02(null, fbUserSession2, 49653);
                        try {
                            Long l = memoryViewModel2.A0A;
                            long jLongValue = l != null ? l.longValue() : -1L;
                            Integer num = memoryViewModel2.A08;
                            long jA01 = AbstractC76803hP.A01(fbUserSession2);
                            if (num != null) {
                                int iIntValue = num.intValue();
                                if (iIntValue == zA0Q) {
                                    c2m9 = C2M9.A0M;
                                } else if (iIntValue == 2) {
                                    c2m9 = C2M9.A0D;
                                } else if (iIntValue == 15) {
                                    c2m9 = C2M9.A02;
                                } else if (iIntValue != 16) {
                                    C18960nH.A0G(C34667GdL.__redex_internal_original_name, AbstractC10760Rg.A0V("Could not map thread key type of ", iIntValue));
                                    c2m9 = null;
                                } else {
                                    c2m9 = C2M9.A01;
                                }
                            } else {
                                c2m9 = null;
                            }
                            threadKeyA01 = AbstractC27695D0e.A01(c2m9, jLongValue, jA01);
                        } catch (Exception e) {
                            C120065lK.A02(c26926Clp.A00, memoryViewModel2, null, 24L, false);
                            C18960nH.A0J("MemoryReplyRepository", "Memory Client Error: exception caught in post send memory viewer reply", e);
                            threadKeyA01 = null;
                        }
                        Message messageA0J = a6p.A0J(fbUserSession2, threadKeyA01, strA0r2);
                        String str5 = ((FbUserSessionImpl) fbUserSession2).A00;
                        C8WK c8wk = new C8WK();
                        c8wk.A09 = memoryViewModel2.A0H;
                        c8wk.A03 = C2A9.A0N;
                        c8wk.A0B = str5;
                        c8wk.A05 = EnumC182988jL.A03;
                        MessageRepliedTo messageRepliedTo = new MessageRepliedTo(c8wk);
                        C5QF c5qf = new C5QF(messageA0J);
                        c5qf.A0G = messageRepliedTo;
                        c5qf.A1Q = 9;
                        Message messageA0g = AbstractC93734aB.A0g(c5qf);
                        NavigationTrigger navigationTriggerA03 = NavigationTrigger.A03("messenger_memories");
                        C5QV c5qv = C5QV.A0j;
                        Preconditions.checkNotNull(navigationTriggerA03, "mNavigationTrigger should not be null");
                        c5qq.A0N(c5qv, null, messageA0g, null, navigationTriggerA03, "messenger_memories", null, false).addListener(new RunnableC28607Ddi(c29680DwZ), AbstractC93734aB.A1F(16434));
                        C120065lK c120065lK = c26926Clp.A00;
                        boolean z6 = false;
                        if (threadKeyA01 != null && !threadKeyA01.A15()) {
                            z6 = true;
                        }
                        C120065lK.A02(c120065lK, memoryViewModel2, null, 22L, !z6);
                        C169037vG.A0D(c41681s6A0R, c57162hE, "");
                    }
                }
                return C0Es.A00;
            case 26:
                View view2 = (View) obj;
                C24750yX.A0G(view2, 0);
                C27602CyP c27602CyP = (C27602CyP) c22549AnT.A01;
                UBW ubw = c27602CyP.A02;
                if (ubw != null) {
                    ubw.onClick(view2);
                }
                DAN dan = (DAN) c22549AnT.A02;
                ((C34185GBj) C273418w.A0D(dan.A02)).A00((FbUserSession) c22549AnT.A00, 1L, c27602CyP.A05, dan.A0O);
                return C0Es.A00;
            case 27:
                C25120Bqn c25120Bqn = (C25120Bqn) c22549AnT.A02;
                if (c25120Bqn.A07) {
                    String str6 = c25120Bqn.A03;
                    if (str6.length() > 0) {
                        C169037vG.A0D(((C2H4) c22549AnT.A01).A00, (C57162hE) c22549AnT.A00, str6);
                    }
                    C169037vG.A0A(((C2H4) c22549AnT.A01).A00, (C57162hE) c22549AnT.A00);
                }
                return C0Es.A00;
            case 28:
                C25120Bqn c25120Bqn2 = (C25120Bqn) c22549AnT.A02;
                if (!c25120Bqn2.A06) {
                    AbstractC26204CYl abstractC26204CYl = c25120Bqn2.A00;
                    Context contextA0B2 = AbstractC22353AkE.A0B(c22549AnT.A01);
                    Integer num2 = c25120Bqn2.A02;
                    String strA0x = AbstractC22356AkH.A0x(c22549AnT.A00);
                    if (abstractC26204CYl instanceof C4g) {
                        C18P.A1I(num2, strA0x);
                        C23104AxB.A00(contextA0B2, ((C4g) abstractC26204CYl).A01, num2, strA0x);
                    } else {
                        C18P.A1I(num2, strA0x);
                        ((C25687C4h) abstractC26204CYl).A02.A05(contextA0B2, num2, strA0x);
                    }
                }
                return C0Es.A00;
            case 29:
                List listA0x = AbstractC22355AkG.A0x(obj);
                if (!listA0x.isEmpty()) {
                    AbstractC165627oS.A0N().A04(new RunnableC28859Dhw((FbUserSession) c22549AnT.A00, (C869642t) c22549AnT.A01, (InterfaceC78183kB) c22549AnT.A02, listA0x));
                }
                return C0Es.A00;
            case 30:
                ImmutableList immutableList = (ImmutableList) obj;
                C24750yX.A0G(immutableList, 0);
                MontageCard montageCard = (MontageCard) AbstractC12100Xa.A0a(immutableList, 0);
                if (montageCard != null) {
                    MontageBucketPreview montageBucketPreviewA01 = MontageViewerIntenHandler.A01(montageCard);
                    function1 = (Function1) c22549AnT.A01;
                    objA0r = MontageViewerIntenHandler.A00((Context) c22549AnT.A00, montageBucketPreviewA01, montageCard);
                    function1.invoke(objA0r);
                }
                return C0Es.A00;
            case 31:
                Uri uri = (Uri) obj;
                C24750yX.A0G(uri, 0);
                MontageViewerReactionsComposerEmojiView montageViewerReactionsComposerEmojiView = (MontageViewerReactionsComposerEmojiView) c22549AnT.A02;
                montageViewerReactionsComposerEmojiView.post(new RunnableC28860Dhx(uri, (FbUserSession) c22549AnT.A01, montageViewerReactionsComposerEmojiView, (Emoji) c22549AnT.A00));
                return C0Es.A00;
            case 32:
                C30301EHg c30301EHg = ((C31961EwR) c22549AnT.A02).A02.A00;
                c30301EHg.A00 = true;
                c30301EHg.A04();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C6YA c6ya = (C6YA) obj;
                if (c6ya == null) {
                    AbstractC22356AkH.A1S(c22549AnT.A00);
                    ((LC1) c22549AnT.A02).A00();
                } else {
                    AbstractC22356AkH.A1S(c22549AnT.A01);
                    ((LC1) c22549AnT.A02).A01(c6ya);
                }
                return C0Es.A00;
            case 34:
                C24750yX.A0G(null, 0);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                ArrayList arrayListA0t = null;
                if (mailboxNullable != null && (number = (Number) mailboxNullable.value) != null) {
                    long jLongValue2 = number.longValue();
                    ListenableFuture listenableFutureA09 = C1E6.A09(((ThreadKey) c22549AnT.A00).A1F() ? ThreadKey.A02(jLongValue2) : ThreadKey.A01(jLongValue2));
                    C24750yX.A0C(listenableFutureA09);
                    return listenableFutureA09;
                }
                ThreadKey threadKey = (ThreadKey) c22549AnT.A00;
                boolean zA1C = threadKey.A1C();
                if (zA1C) {
                    arrayListA0t = AnonymousClass001.A0t();
                    ImmutableList immutableList2 = ((ThreadSummary) c22549AnT.A01).A1B;
                    C24750yX.A0C(immutableList2);
                    ArrayList arrayListA1R = AnonymousClass177.A1R(immutableList2);
                    Iterator<E> it2 = immutableList2.iterator();
                    while (it2.hasNext()) {
                        String str7 = AbstractC93734aB.A0j(it2).A05.A0G.f3830id;
                        C24750yX.A0C(str7);
                        AbstractC22360AkL.A1T(C18O.A0c(str7), arrayListA0t, arrayListA1R);
                    }
                    if (arrayListA0t.isEmpty()) {
                        throw C18N.A0k();
                    }
                }
                C479529d c479529d = new C479529d();
                C112715Pz c112715Pz = (C112715Pz) C273418w.A0D(((C112705Py) c22549AnT.A02).A00);
                long j = threadKey.A04;
                ThreadSummary threadSummary = (ThreadSummary) c22549AnT.A01;
                String str8 = threadSummary.A26;
                if (str8 != null) {
                    long j2 = Long.parseLong(str8);
                    if (Long.valueOf(j2) != null) {
                        String str9 = threadSummary.A1s;
                        C22406Al6 c22406Al6 = new C22406Al6(c479529d.A00(new C29959E3a(threadKey, 40), true, false), 11);
                        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c112715Pz, 0);
                        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, c22406Al6);
                        C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rA0P, new NsP(mailboxFutureImplA06, c112715Pz, str9, arrayListA0t, j, j2, zA1C), false);
                        C18960nH.A0N("MsysShimLookupService", "got null thread Pk for %d", C18N.A1a(j));
                        return c479529d.A00;
                    }
                }
                throw AnonymousClass001.A0O();
            case 36:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
            default:
                C56332fO c56332fOA0F = AbstractC22356AkH.A0F(obj);
                C22710AqA.A02(c56332fOA0F, (CO2) c22549AnT.A01, null, null, null);
                C22710AqA.A01(c56332fOA0F, (CO4) c22549AnT.A00, null, null, null);
                return c56332fOA0F;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                String str10 = (String) obj;
                return ((C150636zf) c22549AnT.A00).ATP(((C25696C4t) c22549AnT.A02).A01, (ThreadKey) c22549AnT.A01, (str10 == null || (lA0g = AbstractC18180ln.A0g(str10)) == null) ? -1L : lA0g.longValue());
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                InterfaceC21908AcS interfaceC21908AcS = (InterfaceC21908AcS) obj;
                C24750yX.A0G(interfaceC21908AcS, 0);
                InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
                C186248pg c186248pg = (C186248pg) interfaceC164647mX.B09(C69M.A00);
                if (c186248pg == null || !c186248pg.A00) {
                    B6D b6d = (B6D) c22549AnT.A02;
                    InterfaceC30126E9m interfaceC30126E9m = b6d.threadActionHandler;
                    if (interfaceC30126E9m != null) {
                        Bundle bundleA0G = C18N.A0G();
                        bundleA0G.putString("MESSAGE_ID", ((AbstractC187088rA) interfaceC164647mX).A08);
                        interfaceC30126E9m.CZY(112, bundleA0G);
                    } else {
                        Context contextRequireContext = b6d.requireContext();
                        ThreadKey threadKey2 = (ThreadKey) c22549AnT.A01;
                        long jA0A = AbstractC93754aD.A0A(AbstractC18180ln.A0g(((AbstractC187088rA) interfaceC164647mX).A08));
                        AnonymousClass473 anonymousClass473 = (AnonymousClass473) c22549AnT.A00;
                        int iA0A = AbstractC165627oS.A0A(threadKey2, anonymousClass473, 1);
                        MailboxFeature mailboxFeatureA0Z = AbstractC22355AkG.A0Z(anonymousClass473, 99772);
                        long jA0x = threadKey2.A0x();
                        InterfaceExecutorC879147r interfaceExecutorC879147rA0P2 = C18N.A0P(mailboxFeatureA0Z, 0);
                        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P2);
                        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P2, new C28287DTh(iA0A, jA0A, jA0x, mailboxFeatureA0Z, mailboxFutureImplA04), false);
                        mailboxFutureImplA04.addResultCallback(new C22570Anp(41, contextRequireContext, threadKey2, anonymousClass473));
                    }
                } else {
                    Fragment fragment = (Fragment) c22549AnT.A02;
                    Context contextRequireContext2 = fragment.requireContext();
                    Object obj3 = c22549AnT.A01;
                    String str11 = ((AbstractC187088rA) interfaceC164647mX).A08;
                    Object obj4 = c22549AnT.A00;
                    C24750yX.A0G(obj3, 1);
                    C18O.A1L(str11, 2, obj4);
                    AbstractC42681u7.A02(null, AbstractC22353AkE.A14(), new C29026Dlo(obj3, obj4, contextRequireContext2, str11, null, 13), AbstractC22356AkH.A13(fragment), 2);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                function1 = ((C9OY) c22549AnT.A02).A05;
                objA0r = ((Function1) c22549AnT.A00).invoke(c22549AnT.A01);
                function1.invoke(objA0r);
                return C0Es.A00;
            case 44:
                C4b5 c4b52 = (C4b5) obj;
                C24750yX.A0G(c4b52, 0);
                AMQ amq = (AMQ) c22549AnT.A02;
                InterfaceC164647mX interfaceC164647mX2 = ((C131016Ek) ((InterfaceC21908AcS) c22549AnT.A01)).A00;
                FbUserSession fbUserSession3 = (FbUserSession) c22549AnT.A00;
                ThreadKey threadKey3 = amq.A00;
                Context contextA0B3 = AbstractC93734aB.A0B(c4b52.A00());
                C18O.A1K(interfaceC164647mX2, 0, fbUserSession3);
                C9II c9ii = (C9II) interfaceC164647mX2.B09(AMA.A00);
                if (c9ii != null) {
                    C272118f.A01(69123);
                    String str12 = null;
                    if (interfaceC164647mX2 instanceof C5WZ) {
                        photoA08 = ((C5WZ) interfaceC164647mX2).A08();
                        if (photoA08 != null) {
                            str12 = photoA08.A0G;
                        }
                        if (interfaceC164647mX2 instanceof C5W2) {
                            str3 = "";
                            if (interfaceC164647mX2 instanceof C113955Wf) {
                                C113955Wf c113955Wf = (C113955Wf) interfaceC164647mX2;
                                if (c113955Wf.A06 instanceof C139886ge) {
                                    str3 = c113955Wf.A0C;
                                }
                            }
                        } else {
                            str3 = ((C5W2) interfaceC164647mX2).A03;
                        }
                        String str13 = c9ii.A03;
                        String str14 = c9ii.A01;
                        Long l2 = c9ii.A00;
                        int iLongValue = l2 == null ? (int) l2.longValue() : 0;
                        String str15 = c9ii.A04;
                        String strA0x2 = AbstractC22353AkE.A0x(threadKey3);
                        Integer num3 = C0RG.A01;
                        AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mX2;
                        C5W0 c5w0 = abstractC187088rA.A05;
                        GFU.A00(contextA0B3, EnumC52224Pgn.TEXT, fbUserSession3, num3, str13, str14, str15, strA0x2, str3, c5w0.A07, c5w0.A09, abstractC187088rA.A08, str12, iLongValue);
                    } else {
                        if (interfaceC164647mX2 instanceof C113955Wf) {
                            InterfaceC22064Af0 interfaceC22064Af0 = ((C113955Wf) interfaceC164647mX2).A06;
                            if (interfaceC22064Af0 instanceof C139886ge) {
                                photoA08 = ((C139886ge) interfaceC22064Af0).A00;
                                str12 = photoA08.A0G;
                            }
                        }
                        if (interfaceC164647mX2 instanceof C5W2) {
                        }
                        String str132 = c9ii.A03;
                        String str142 = c9ii.A01;
                        Long l22 = c9ii.A00;
                        if (l22 == null) {
                        }
                        String str152 = c9ii.A04;
                        String strA0x22 = AbstractC22353AkE.A0x(threadKey3);
                        Integer num32 = C0RG.A01;
                        AbstractC187088rA abstractC187088rA2 = (AbstractC187088rA) interfaceC164647mX2;
                        C5W0 c5w02 = abstractC187088rA2.A05;
                        GFU.A00(contextA0B3, EnumC52224Pgn.TEXT, fbUserSession3, num32, str132, str142, str152, strA0x22, str3, c5w02.A07, c5w02.A09, abstractC187088rA2.A08, str12, iLongValue);
                    }
                }
                return C0Es.A00;
            case 45:
                C24622Bil c24622Bil = (C24622Bil) c22549AnT.A02;
                CXs cXs = c24622Bil.A02;
                C479229a c479229a = (C479229a) c22549AnT.A01;
                Context contextA00 = AbstractC480329m.A00(c479229a);
                CJV cjv2 = c24622Bil.A01;
                CharSequence charSequenceA082 = C169037vG.A08(c479229a.A06, (C57162hE) c22549AnT.A00);
                if (charSequenceA082 == null || (string2 = charSequenceA082.toString()) == null || (strA0r = AbstractC93744aC.A0r(string2)) == null) {
                    strA0r = "";
                }
                C24750yX.A0G(cjv2, 1);
                C23149Ay1 c23149Ay1 = ((C50) cXs).A03;
                BTO btoA02 = c23149Ay1.A02();
                if (btoA02 != null) {
                    if (cjv2 == CJV.A04) {
                        brd = new BRD(null, null, strA0r, btoA02.A01, "custom", false);
                    } else {
                        if (cjv2 == CJV.A03) {
                            brd = (BRD) btoA02.A00;
                        }
                        if (cjv2 != CJV.A02) {
                            C23149Ay1.A01(contextA00, c23149Ay1, null);
                        }
                        c0wc = c23149Ay1.A0F;
                        do {
                            value = c0wc.getValue();
                            C23937BRo c23937BRo = (C23937BRo) value;
                            cjv = CJV.A03;
                            z = c23937BRo.A08;
                            z2 = c23937BRo.A06;
                            z3 = c23937BRo.A07;
                            list = c23937BRo.A04;
                            list2 = c23937BRo.A03;
                            charSequence = c23937BRo.A01;
                            str2 = c23937BRo.A02;
                            z4 = c23937BRo.A05;
                            C18P.A1K(list, list2);
                        } while (!c0wc.AH4(value, new C23937BRo(cjv, charSequence, str2, list, list2, z, z2, z3, z4)));
                    }
                    C23149Ay1.A00(contextA00, brd, c23149Ay1);
                    if (cjv2 != CJV.A02) {
                    }
                    c0wc = c23149Ay1.A0F;
                    do {
                        value = c0wc.getValue();
                        C23937BRo c23937BRo2 = (C23937BRo) value;
                        cjv = CJV.A03;
                        z = c23937BRo2.A08;
                        z2 = c23937BRo2.A06;
                        z3 = c23937BRo2.A07;
                        list = c23937BRo2.A04;
                        list2 = c23937BRo2.A03;
                        charSequence = c23937BRo2.A01;
                        str2 = c23937BRo2.A02;
                        z4 = c23937BRo2.A05;
                        C18P.A1K(list, list2);
                    } while (!c0wc.AH4(value, new C23937BRo(cjv, charSequence, str2, list, list2, z, z2, z3, z4)));
                }
                return C0Es.A00;
            case 46:
                function1 = ((C24791BlU) c22549AnT.A02).A06;
                CharSequence charSequenceA083 = C169037vG.A08(((C479229a) c22549AnT.A01).A06, (C57162hE) c22549AnT.A00);
                if (charSequenceA083 == null || (string = charSequenceA083.toString()) == null || (objA0r = AbstractC93744aC.A0r(string)) == null) {
                    objA0r = "";
                }
                function1.invoke(objA0r);
                return C0Es.A00;
            case 47:
                ((C195809Lb) c22549AnT.A02).A04.invoke(Integer.valueOf(((C0CN) c22549AnT.A01).element), Integer.valueOf(((C0CN) c22549AnT.A00).element));
                return C0Es.A00;
            case 49:
                C24750yX.A0G(obj, 0);
                C179278bm c179278bm = (C179278bm) c22549AnT.A02;
                FbUserSession fbUserSession4 = (FbUserSession) c22549AnT.A00;
                C181488gO c181488gO = (C181488gO) c22549AnT.A01;
                AbstractC165617oR.A19(c179278bm.A04, fbUserSession4, 0);
                if (C18N.A1X(C1CO.A08(), 36326386713254977L)) {
                    ((C34419GQl) C273418w.A0D(c179278bm.A05)).A06(fbUserSession4);
                    Message message = c181488gO.A03;
                    if (message == null || (secretStringA0F = message.A0F()) == null || (str = secretStringA0F.A00) == null) {
                        str = "";
                    }
                    InterfaceC141096ir interfaceC141096ir = c179278bm.A00;
                    if (interfaceC141096ir != null) {
                        C27797D4s c27797D4s = new C27797D4s();
                        C2N6.A07(str, "message");
                        interfaceC141096ir.BjS(C27797D4s.A00(new SavedRepliesKeyboardOpenParams(str, C0RG.A01), c27797D4s), AbstractC165597oP.A00(57));
                    }
                }
                return C0Es.A00;
        }
    }

    public static Object A06(C22549AnT c22549AnT) {
        C25161BrS c25161BrS = (C25161BrS) c22549AnT.A02;
        FbUserSession fbUserSession = c25161BrS.A00;
        BQH bqh = c25161BrS.A01;
        C41681s6 c41681s6 = ((C479229a) c22549AnT.A01).A06;
        GCR gcr = (GCR) AbstractC165617oR.A0o(c22549AnT.A00);
        BQH bqh2 = c25161BrS.A01;
        String str = bqh2.A03;
        gcr.A00(FMO.QUICKSILVER, EnumC56834SXw.A02, null, str, null, bqh2.A02);
        Map mapA0x = C18O.A0x("xma_thread_id", c25161BrS.A03);
        C24750yX.A0G(fbUserSession, 1);
        FbInjector.A00();
        String str2 = bqh.A03;
        C29979E3u c29979E3uA00 = C29979E3u.A00(mapA0x, c41681s6, c25161BrS, bqh, 32);
        C29979E3u c29979E3uA002 = C29979E3u.A00(mapA0x, c41681s6, c25161BrS, bqh, 33);
        C24750yX.A0G(str2, 0);
        C58472je c58472jeA0H = AbstractC22352AkD.A0H(141);
        c58472jeA0H.A0A("world_id", str2);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A01(c58472jeA0H, "input");
        C1E6.A0E(new C28533DcN(c29979E3uA002, c29979E3uA00, 13), AbstractC22360AkL.A0k(fbUserSession, C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(BCV.class, "HorizonJoinWorldLinkGenerationMutation", null, null, "fbandroid", 1684089875, 0, 2527656864L, 2527656864L, false, true))), AbstractC93734aB.A1F(16437));
        return C0Es.A00;
    }

    public static Object A07(C22549AnT c22549AnT) {
        if (((InterfaceC36411HRl) c22549AnT.A00).As9() == 84) {
            C26912Clb c26912Clb = (C26912Clb) c22549AnT.A01;
            C62112rg c62112rgA0A = C18O.A0A(C18P.A0J(((C24499Bgm) c22549AnT.A02).A02), "messenger_friending_event");
            if (c62112rgA0A.isSampled()) {
                C23279B0l c23279B0l = new C23279B0l();
                c23279B0l.A01(EnumC81693qi.A1b, "type");
                C23280B0m c23280B0m = new C23280B0m();
                AbstractC22355AkG.A18(C2KS.A06, c23280B0m, c23279B0l);
                c62112rgA0A.A0B();
                C62112rg.A01(c26912Clb.A00, c23280B0m, c62112rgA0A);
                c62112rgA0A.Beo();
            }
        }
        return C0Es.A00;
    }

    public static Object A08(C22549AnT c22549AnT) {
        C24733BkY c24733BkY = (C24733BkY) c22549AnT.A02;
        C22711AqC c22711AqC = c24733BkY.A03;
        InterfaceC881248q interfaceC881248q = (InterfaceC881248q) c22549AnT.A01;
        C22710AqA c22710AqAA00 = c22711AqC.A00(AbstractC480329m.A00(interfaceC881248q));
        HighlightsFeedContent highlightsFeedContent = c24733BkY.A04;
        C22710AqA.A06(CO4.A01, null, c22710AqAA00, null, highlightsFeedContent);
        int i = highlightsFeedContent.A01;
        String str = highlightsFeedContent.A0N;
        if (AbstractC27691D0a.A01(Integer.valueOf(i)) != CLU.A0N || str == null) {
            UserKey userKeyA00 = UserKey.A00(highlightsFeedContent.A0L);
            C22487AmR c22487AmR = c24733BkY.A05;
            C24750yX.A0G(c22487AmR, 1);
            Iterator<E> it = c22487AmR.A02.iterator();
            while (it.hasNext() && !C24750yX.areEqual(userKeyA00, ((MontageBucketPreview) it.next()).A06)) {
            }
            AbstractC27692D0b.A01(c24733BkY.A02, highlightsFeedContent, null, true);
        } else {
            AbstractC27692D0b.A00(AbstractC22356AkH.A08(interfaceC881248q), c24733BkY.A00, EnumC93794aH.A1V, str);
        }
        return C0Es.A00;
    }

    @NeverInline
    public static void A09(C1724983t c1724983t, Object obj, Set set, int i) {
        c1724983t.A00(set, new C188458uW(obj, i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C147796up c147796up;
        Boolean bool;
        C146356sR c146356sR;
        Object obj2;
        InterfaceC30090E8c interfaceC30090E8c;
        int i = this.f961$t;
        switch (i) {
            case 0:
                return A01(obj, this);
            case 1:
                return A02(obj, this);
            case 2:
                return A00(obj, this);
            case 3:
                return new C23107AxE((Application) this.A00, (FbUserSession) this.A01, (C25730CAu) this.A02);
            case 4:
                if ((obj instanceof C469324p) && ((C469124m) this.A01).A02 != null) {
                    new PinReminderBottomSheetFragment().A0x(((FragmentActivity) this.A00).BH4(), C18M.A00(827));
                }
                return C0Es.A00;
            case 5:
                return A03(obj, this);
            case 6:
                return A07(this);
            case 7:
                return A06(this);
            case 8:
                C24081Ba2 c24081Ba2 = (C24081Ba2) this.A02;
                C2JG c2jg = (C2JG) this.A01;
                AbstractC22352AkD.A1T(this.A00);
                if (!AbstractC165627oS.A1Y(c2jg) && (interfaceC30090E8c = c24081Ba2.A00) != null) {
                    interfaceC30090E8c.Bp4();
                }
                return C0Es.A00;
            case 9:
                return A04(obj, this);
            case 10:
                return A08(this);
            case 11:
                C24750yX.A0G(obj, 0);
                throw AnonymousClass001.A0R("fbUserSession");
            case 12:
                C25036BpR c25036BpR = (C25036BpR) this.A02;
                long j = C25036BpR.A06;
                String str = c25036BpR.A04.A0N;
                if (str != null) {
                    AbstractC27692D0b.A00(AbstractC480329m.A00((InterfaceC881248q) this.A01), (FbUserSession) this.A00, EnumC93794aH.A1V, str);
                }
                return C0Es.A00;
            case 13:
            case 14:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
            case 34:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
            case 44:
            case 45:
            case 46:
            case 47:
            default:
                return A05(obj, this, i);
            case 15:
                C56332fO c56332fO = (C56332fO) obj;
                C24750yX.A0G(c56332fO, 0);
                EJ2 ej2 = (EJ2) this.A00;
                String strValueOf = String.valueOf(ej2.A04);
                AbstractMap abstractMap = (AbstractMap) this.A01;
                Number number = (Number) abstractMap.get("absolute_position");
                int iIntValue = number != null ? number.intValue() : 0;
                Number number2 = (Number) abstractMap.get("relative_position");
                C22710AqA.A05(c56332fO, (Integer) abstractMap.get("story_page_index"), strValueOf, iIntValue, number2 != null ? number2.intValue() : ej2.A02, false);
                return c56332fO;
            case 16:
                C22710AqA c22710AqAA00 = ((C22711AqC) this.A00).A00(AbstractC22353AkE.A0B(this.A01));
                C24501Bgo c24501Bgo = (C24501Bgo) this.A02;
                C22710AqA.A06(CO4.A0A, null, c22710AqAA00, null, c24501Bgo.A02);
                FriendsTabFragment friendsTabFragment = c24501Bgo.A01.A00;
                if (friendsTabFragment.getContext() != null) {
                    FbUserSession fbUserSession = friendsTabFragment.A03;
                    Preconditions.checkNotNull(fbUserSession);
                    C1C7.A03(friendsTabFragment.A0F, fbUserSession, 82500);
                }
                return C0Es.A00;
            case 17:
                Uri uri = (Uri) obj;
                C24750yX.A0G(uri, 0);
                GIT.A00((Context) this.A00, uri, (FbUserSession) this.A01, (GIT) this.A02);
                return C0Es.A00;
            case 18:
                Uri uri2 = (Uri) obj;
                C24750yX.A0G(uri2, 0);
                ((GTB) C273418w.A0D(((GIT) this.A02).A01)).A0D((Context) this.A00, uri2, (FbUserSession) this.A01, EnumC93794aH.A13);
                return C0Es.A00;
            case 19:
                Number number3 = (Number) obj;
                if (number3 == null || number3.intValue() != 1) {
                    AbstractC22352AkD.A1R(this.A00);
                } else {
                    Context context = (Context) this.A01;
                    Intent intentA0E = C18N.A0E(context, AuthLockChatActivity.class);
                    intentA0E.putExtra("new_intent", (Intent) this.A02);
                    AbstractC22359AkK.A16(context, intentA0E);
                }
                return C0Es.A00;
            case 36:
                C148196vc c148196vc = (C148196vc) obj;
                AbstractC22421AlL abstractC22421AlL = (AbstractC22421AlL) this.A02;
                InterfaceC164877mu interfaceC164877mu = abstractC22421AlL.A0e;
                c147796up = interfaceC164877mu;
                if (interfaceC164877mu != 0) {
                    c148196vc.A06 = interfaceC164877mu;
                    c148196vc.A01 = abstractC22421AlL.A04;
                    ThreadKey threadKey = abstractC22421AlL.A0a;
                    bool = threadKey;
                    if (threadKey != 0) {
                        c148196vc.A02 = threadKey;
                        c148196vc.A04 = abstractC22421AlL.A0d;
                        C137926d9 c137926d9 = (C137926d9) abstractC22421AlL.A0x.getValue();
                        c146356sR = c137926d9;
                        if (c137926d9 != 0) {
                            c148196vc.A05 = c137926d9;
                            c148196vc.A07 = (C148256vi) AbstractC165607oQ.A14(this.A00);
                            c148196vc.A03 = abstractC22421AlL.A0K();
                            boolean zA0p = abstractC22421AlL.A0p();
                            Object objValueOf = Boolean.valueOf(zA0p);
                            obj2 = objValueOf;
                            if (objValueOf != null) {
                                c148196vc.A0B = zA0p;
                                c148196vc.A0A = true;
                                c148196vc.A08 = abstractC22421AlL.A0u;
                                int iA00 = ((C113775Vj) this.A01).A00(threadKey, false);
                                Integer numValueOf = Integer.valueOf(iA00);
                                if (numValueOf != null) {
                                    c148196vc.A00 = iA00;
                                    return new C148266vj(c148196vc);
                                }
                                Preconditions.checkNotNull(numValueOf);
                            } else {
                                Preconditions.checkNotNull(obj2);
                            }
                        } else {
                            Preconditions.checkNotNull(c146356sR);
                        }
                    } else {
                        Preconditions.checkNotNull(bool);
                    }
                } else {
                    Preconditions.checkNotNull(c147796up);
                }
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                final C148766wZ c148766wZ = (C148766wZ) obj;
                C273418w c273418w = (C273418w) this.A01;
                ImmutableSet immutableSet = AbstractC22421AlL.A1Z;
                C148316vo c148316vo = (C148316vo) C273418w.A0D(c273418w);
                Preconditions.checkNotNull(c148316vo);
                c148766wZ.A02 = c148316vo;
                AbstractC22421AlL abstractC22421AlL2 = (AbstractC22421AlL) this.A02;
                c148766wZ.A00 = new C148696wS();
                InterfaceC164337lz interfaceC164337lz = (InterfaceC164337lz) AbstractC165607oQ.A14(this.A00);
                c147796up = interfaceC164337lz;
                if (interfaceC164337lz != 0) {
                    c148766wZ.A01 = interfaceC164337lz;
                    boolean zA1X = C18N.A1X(abstractC22421AlL2.A0Q(), 36317410238804482L);
                    Boolean boolValueOf = Boolean.valueOf(zA1X);
                    bool = boolValueOf;
                    if (boolValueOf != null) {
                        c148766wZ.A03 = zA1X;
                        return new InterfaceC164527mK(c148766wZ) { // from class: X.6wa
                            public HashSet A00;
                            public boolean A01;
                            public final C148696wS A02;
                            public final InterfaceC164337lz A03;
                            public final C148316vo A04;
                            public final boolean A05;

                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                boolean z = c148766wZ.A03;
                                Boolean boolValueOf2 = Boolean.valueOf(z);
                                Boolean bool2 = boolValueOf2;
                                if (boolValueOf2 != null) {
                                    this.A05 = z;
                                    InterfaceC164337lz interfaceC164337lz2 = c148766wZ.A01;
                                    bool2 = interfaceC164337lz2;
                                    if (interfaceC164337lz2 != 0) {
                                        this.A03 = interfaceC164337lz2;
                                        this.A02 = c148766wZ.A00;
                                        C148316vo c148316vo2 = c148766wZ.A02;
                                        bool2 = c148316vo2;
                                        if (c148316vo2 != 0) {
                                            this.A04 = c148316vo2;
                                            this.A00 = null;
                                            return;
                                        }
                                    }
                                }
                                Preconditions.checkNotNull(bool2);
                                throw C0RU.createAndThrow();
                            }

                            public static final void A00(C148696wS c148696wS, InterfaceC164337lz interfaceC164337lz2, C148316vo c148316vo2, SendBumpEvent sendBumpEvent, C137236bs c137236bs, boolean z) throws ExecutionException, InterruptedException, TimeoutException {
                                C24750yX.A0G(c137236bs, 0);
                                C24750yX.A0H(sendBumpEvent, 1, interfaceC164337lz2);
                                C24750yX.A0G(c148316vo2, 4);
                                String strA0j = AbstractC93744aC.A0j();
                                C24750yX.A0G(strA0j, 2);
                                Context context2 = c137236bs.A00;
                                FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(context2);
                                int iHashCode = strA0j.hashCode();
                                String strAzh = interfaceC164337lz2.Azh();
                                if (!C24750yX.areEqual(strAzh, "AdapterSender")) {
                                    AbstractC142176kw.A06(fbUserSessionA0M, Integer.valueOf(iHashCode), true);
                                }
                                AnonymousClass813 anonymousClass813 = new AnonymousClass813();
                                anonymousClass813.A03(z ? "bump" : "text");
                                String str2 = sendBumpEvent.A03;
                                C24750yX.A0G(str2, 0);
                                new C22373AkZ(str2, 34).invoke(anonymousClass813);
                                String strA00 = AbstractC147366u7.A00(C0RG.A07);
                                anonymousClass813.A04(strA00);
                                new C29698Dwr(sendBumpEvent.A00, 6).invoke(anonymousClass813);
                                anonymousClass813.A01(iHashCode);
                                AbstractC167517se.A02(c137236bs, new C1513872m(anonymousClass813));
                                C81A c81a = new C81A();
                                c81a.A01(iHashCode);
                                AbstractC167517se.A02(c137236bs, new C1516573r(c81a));
                                C113905Vz c113905Vz = new C113905Vz();
                                c113905Vz.A02 = context2.getString(2132019516);
                                C1298369i c1298369i = C1298369i.A00;
                                String str3 = sendBumpEvent.A02;
                                C24750yX.A0G(str3, 2);
                                C6m0 c6m0 = new C6m0();
                                c6m0.A01 = "";
                                c6m0.A00 = str3;
                                c6m0.A02 = true;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c113905Vz.A01(c1298369i, c6m0);
                                c113905Vz.A01(C5WU.A00, sendBumpEvent.A01);
                                c113905Vz.A0A = strA0j;
                                c113905Vz.A09 = null;
                                c148316vo2.A00(c113905Vz);
                                C5W2 c5w2 = new C5W2(c113905Vz);
                                String strA002 = c148696wS != null ? c148696wS.A00(context2, fbUserSessionA0M, null, c5w2) : null;
                                AbstractC142176kw.A02(fbUserSessionA0M, AbstractC10760Rg.A0P(strAzh, ':', iHashCode), iHashCode);
                                AbstractC142176kw.A03(fbUserSessionA0M, strA002, iHashCode);
                                interfaceC164337lz2.CvF(fbUserSessionA0M, null, c5w2, strA00, strA002);
                            }

                            @Override // p000X.InterfaceC164527mK
                            public /* bridge */ /* synthetic */ Set Aqu() {
                                HashSet hashSet = this.A00;
                                if (hashSet != null) {
                                    return hashSet;
                                }
                                HashSet hashSet2 = new HashSet(Arrays.asList(SendBumpEvent.class));
                                this.A00 = hashSet2;
                                return hashSet2;
                            }

                            @Override // p000X.InterfaceC164527mK
                            public String BKa() {
                                return "BumpPlugin";
                            }

                            @Override // p000X.InterfaceC164527mK
                            public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) throws ExecutionException, InterruptedException, TimeoutException {
                                if (composerEvent instanceof SendBumpEvent) {
                                    if (!this.A01) {
                                        this.A01 = true;
                                    }
                                    InterfaceC164337lz interfaceC164337lz2 = this.A03;
                                    C148316vo c148316vo2 = this.A04;
                                    A00(this.A02, interfaceC164337lz2, c148316vo2, (SendBumpEvent) composerEvent, c137236bs, this.A05);
                                }
                            }

                            @Override // p000X.InterfaceC164527mK
                            public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
                                if (z || this.A01) {
                                    return;
                                }
                                this.A01 = true;
                            }
                        };
                    }
                    Preconditions.checkNotNull(bool);
                    throw C0RU.createAndThrow();
                }
                Preconditions.checkNotNull(c147796up);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                final C149166xH c149166xH = (C149166xH) obj;
                C273418w c273418w2 = (C273418w) this.A00;
                ImmutableSet immutableSet2 = AbstractC22421AlL.A1Z;
                C146096ru c146096ru = (C146096ru) C273418w.A0D(c273418w2);
                Preconditions.checkNotNull(c146096ru);
                c149166xH.A00 = c146096ru;
                C149176xI c149176xI = (C149176xI) AbstractC165617oR.A0o(this.A01);
                c147796up = c149176xI;
                if (c149176xI != 0) {
                    c149166xH.A01 = c149176xI;
                    ThreadKey threadKey2 = ((AbstractC22421AlL) this.A02).A0a;
                    bool = threadKey2;
                    if (threadKey2 != 0) {
                        c149166xH.A02 = threadKey2;
                        return new InterfaceC164527mK(c149166xH) { // from class: X.6xJ
                            public HashSet A00;
                            public boolean A01;
                            public final C146096ru A02;
                            public final C149176xI A03;
                            public final ThreadKey A04;
                            public final C146906tL A05;
                            public final C146906tL A06;

                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                C146906tL c146906tL = new C146906tL();
                                c146906tL.A00 = 0;
                                this.A05 = c146906tL;
                                this.A06 = new C146906tL();
                                C149176xI c149176xI2 = c149166xH.A01;
                                C149176xI c149176xI3 = c149176xI2;
                                if (c149176xI2 != null) {
                                    this.A03 = c149176xI2;
                                    ThreadKey threadKey3 = c149166xH.A02;
                                    c149176xI3 = threadKey3;
                                    if (threadKey3 != 0) {
                                        this.A04 = threadKey3;
                                        C146096ru c146096ru2 = c149166xH.A00;
                                        c149176xI3 = c146096ru2;
                                        if (c146096ru2 != 0) {
                                            this.A02 = c146096ru2;
                                            this.A00 = null;
                                            return;
                                        }
                                    }
                                }
                                Preconditions.checkNotNull(c149176xI3);
                                throw C0RU.createAndThrow();
                            }

                            private void A00(InterfaceC1518978u interfaceC1518978u, final C137236bs c137236bs) {
                                if (this.A01) {
                                    return;
                                }
                                C149176xI c149176xI2 = this.A03;
                                ThreadKey threadKey3 = this.A04;
                                C146906tL c146906tL = this.A06;
                                C146906tL c146906tL2 = this.A05;
                                C24750yX.A0G(c137236bs, 0);
                                C24750yX.A0G(c149176xI2, 1);
                                C24750yX.A0G(threadKey3, 2);
                                C24750yX.A0G(interfaceC1518978u, 3);
                                C24750yX.A0G(c146906tL, 4);
                                C24750yX.A0G(c146906tL2, 5);
                                c146906tL.A00 = null;
                                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) C273318u.A05(c137236bs.A00, 65552);
                                FbUserSession fbUserSession2 = C19p.A07;
                                final FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
                                final Function0 function0 = new Function0(fbUserSessionA06, c137236bs) { // from class: X.7tC
                                    public final WeakReference A00;
                                    public final FbUserSession A01;

                                    {
                                        C24750yX.A0G(fbUserSessionA06, 1);
                                        this.A01 = fbUserSessionA06;
                                        this.A00 = new WeakReference(c137236bs);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        C137236bs c137236bs2 = (C137236bs) this.A00.get();
                                        if (c137236bs2 != null) {
                                            AbstractC167517se.A02(c137236bs2, new AvatarUpdatedEvent());
                                        }
                                        return C0Es.A00;
                                    }
                                };
                                AvatarConfigRepository avatarConfigRepository = (AvatarConfigRepository) c149176xI2.A00.A00.get();
                                InterfaceC22096Afe interfaceC22096Afe = new InterfaceC22096Afe() { // from class: X.7tE
                                    @Override // p000X.InterfaceC22096Afe
                                    public void Bzg() {
                                        function0.invoke();
                                    }

                                    @Override // p000X.InterfaceC22096Afe
                                    public void CcG() {
                                        function0.invoke();
                                    }
                                };
                                List list = avatarConfigRepository.A02;
                                synchronized (list) {
                                    list.add(interfaceC22096Afe);
                                }
                                c146906tL2.A00 = 10;
                                C1509870t c1509870t = (C1509870t) AbstractC167847tG.A00.get(threadKey3);
                                if (c1509870t != null) {
                                    interfaceC1518978u.Cvj(c1509870t);
                                }
                                this.A01 = true;
                            }

                            @Override // p000X.InterfaceC164527mK
                            public /* bridge */ /* synthetic */ Set Aqu() {
                                HashSet hashSet = this.A00;
                                if (hashSet != null) {
                                    return hashSet;
                                }
                                HashSet hashSet2 = new HashSet(Arrays.asList(DataSourceComposerEvent.class, AvatarHotLikeSendEvent.class, AvatarHotLikeRetryEvent.class, AvatarHotLikeButtonEvent.class, AvatarUpdatedEvent.class));
                                this.A00 = hashSet2;
                                return hashSet2;
                            }

                            @Override // p000X.InterfaceC164527mK
                            public String BKa() {
                                return "AvatarHotLikeButtonPlugin";
                            }

                            @Override // p000X.InterfaceC164527mK
                            public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
                                C130886Ds c130886Ds;
                                C146096ru c146096ru2;
                                ThreadKey threadKey3;
                                FbUserSession fbUserSessionA06;
                                int iIntValue2;
                                if (composerEvent instanceof AvatarHotLikeSendEvent) {
                                    A00(interfaceC1518978u, c137236bs);
                                    C149176xI c149176xI2 = this.A03;
                                    C24750yX.A0G(c149176xI2, 0);
                                    ((C208559vc) C273418w.A0D(c149176xI2.A01)).A00(C0RG.A0Y, null, null, "", "");
                                    return;
                                }
                                if (composerEvent instanceof AvatarHotLikeRetryEvent) {
                                    A00(interfaceC1518978u, c137236bs);
                                    C146906tL c146906tL = this.A05;
                                    C24750yX.A0I(c137236bs, c146906tL);
                                    Number number4 = (Number) c146906tL.A00;
                                    if (number4 == null || (iIntValue2 = number4.intValue()) <= 0) {
                                        return;
                                    }
                                    AbstractC42681u7.A02(null, null, new C43332KdZ(c146906tL, c137236bs, null, iIntValue2, 4), AbstractC93754aD.A10(), 3);
                                    return;
                                }
                                if (composerEvent instanceof AvatarHotLikeButtonEvent) {
                                    A00(interfaceC1518978u, c137236bs);
                                    AvatarHotLikeButtonEvent avatarHotLikeButtonEvent = (AvatarHotLikeButtonEvent) composerEvent;
                                    ThreadKey threadKey4 = this.A04;
                                    C146906tL c146906tL2 = this.A05;
                                    C24750yX.A0G(c137236bs, 0);
                                    C18Q.A0J(1, avatarHotLikeButtonEvent, threadKey4, interfaceC1518978u, c146906tL2);
                                    C1509870t c1509870t = (C1509870t) interfaceC1518978u.AW9(C1509870t.class);
                                    Sticker sticker = avatarHotLikeButtonEvent.A00;
                                    Uri uri3 = sticker.A08;
                                    Sticker sticker2 = c1509870t.A00;
                                    if (C24750yX.areEqual(uri3, sticker2 != null ? sticker2.A08 : null)) {
                                        if (C24750yX.areEqual(AbstractC167847tG.A00.get(threadKey4), c1509870t)) {
                                            return;
                                        }
                                        AbstractC167517se.A02(c137236bs, new AvatarHotLikeRetryEvent());
                                        return;
                                    } else {
                                        c146906tL2.A00 = 10;
                                        C1509870t c1509870t2 = new C1509870t(sticker, avatarHotLikeButtonEvent.A02, avatarHotLikeButtonEvent.A01.A00());
                                        AbstractC167847tG.A00.put(threadKey4, c1509870t2);
                                        interfaceC1518978u.Cvj(c1509870t2);
                                        return;
                                    }
                                }
                                if (composerEvent instanceof AvatarUpdatedEvent) {
                                    A00(interfaceC1518978u, c137236bs);
                                    c146096ru2 = this.A02;
                                    threadKey3 = this.A04;
                                    c130886Ds = (C130886Ds) this.A06.A00;
                                    C24750yX.A0G(c137236bs, 0);
                                    C18Q.A0W(c146096ru2, threadKey3, interfaceC1518978u);
                                    fbUserSessionA06 = AbstractC93754aD.A0M(c137236bs.A00);
                                } else {
                                    if (!(composerEvent instanceof DataSourceComposerEvent)) {
                                        return;
                                    }
                                    Object obj3 = ((DataSourceComposerEvent) composerEvent).A00;
                                    if (!(obj3 instanceof C130886Ds)) {
                                        return;
                                    }
                                    A00(interfaceC1518978u, c137236bs);
                                    c130886Ds = (C130886Ds) obj3;
                                    c146096ru2 = this.A02;
                                    threadKey3 = this.A04;
                                    C146906tL c146906tL3 = this.A06;
                                    C24750yX.A0G(c137236bs, 0);
                                    C24750yX.A0G(c130886Ds, 1);
                                    C24750yX.A0G(c146096ru2, 2);
                                    C24750yX.A0G(threadKey3, 3);
                                    C24750yX.A0G(interfaceC1518978u, 4);
                                    C24750yX.A0G(c146906tL3, 5);
                                    c146906tL3.A00 = c130886Ds;
                                    InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) C273318u.A05(c137236bs.A00, 65552);
                                    FbUserSession fbUserSession2 = C19p.A07;
                                    fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
                                }
                                AbstractC167847tG.A00(fbUserSessionA06, c146096ru2, threadKey3, interfaceC1518978u, c137236bs, c130886Ds);
                            }

                            @Override // p000X.InterfaceC164527mK
                            public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
                                if (z) {
                                    return;
                                }
                                A00(interfaceC1518978u, c137236bs);
                            }
                        };
                    }
                    Preconditions.checkNotNull(bool);
                    throw C0RU.createAndThrow();
                }
                Preconditions.checkNotNull(c147796up);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                final C149196xK c149196xK = (C149196xK) obj;
                C0K4 c0k4 = (C0K4) this.A00;
                ImmutableSet immutableSet3 = AbstractC22421AlL.A1Z;
                InterfaceC164497mH interfaceC164497mH = (InterfaceC164497mH) c0k4.getValue();
                c147796up = interfaceC164497mH;
                if (interfaceC164497mH != 0) {
                    c149196xK.A02 = interfaceC164497mH;
                    C149226xN c149226xN = (C149226xN) AbstractC165617oR.A0o(this.A01);
                    bool = c149226xN;
                    if (c149226xN != 0) {
                        c149196xK.A03 = c149226xN;
                        AbstractC22421AlL abstractC22421AlL3 = (AbstractC22421AlL) this.A02;
                        C146356sR c146356sR2 = abstractC22421AlL3.A0o;
                        c146356sR = c146356sR2;
                        if (c146356sR2 != null) {
                            c149196xK.A05 = c146356sR2;
                            ThreadKey threadKey3 = abstractC22421AlL3.A0a;
                            obj2 = threadKey3;
                            if (threadKey3 != null) {
                                c149196xK.A00 = threadKey3;
                                c149196xK.A01 = abstractC22421AlL3.A0c;
                                c149196xK.A04 = abstractC22421AlL3.A0X();
                                return new InterfaceC164527mK(c149196xK) { // from class: X.6xO
                                    public HashSet A00;
                                    public boolean A01;
                                    public final ThreadKey A02;
                                    public final C6BA A03;
                                    public final InterfaceC164497mH A04;
                                    public final C149226xN A05;
                                    public final InterfaceC36410HRk A06;
                                    public final EBO A07;

                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        InterfaceC164497mH interfaceC164497mH2 = c149196xK.A02;
                                        InterfaceC164497mH interfaceC164497mH3 = interfaceC164497mH2;
                                        if (interfaceC164497mH2 != null) {
                                            this.A04 = interfaceC164497mH2;
                                            this.A06 = c149196xK.A04;
                                            ThreadKey threadKey4 = c149196xK.A00;
                                            interfaceC164497mH3 = threadKey4;
                                            if (threadKey4 != 0) {
                                                this.A02 = threadKey4;
                                                C149226xN c149226xN2 = c149196xK.A03;
                                                interfaceC164497mH3 = c149226xN2;
                                                if (c149226xN2 != 0) {
                                                    this.A05 = c149226xN2;
                                                    C6BA c6ba = c149196xK.A01;
                                                    interfaceC164497mH3 = c6ba;
                                                    if (c6ba != 0) {
                                                        this.A03 = c6ba;
                                                        EBO ebo = c149196xK.A05;
                                                        interfaceC164497mH3 = ebo;
                                                        if (ebo != 0) {
                                                            this.A07 = ebo;
                                                            this.A00 = null;
                                                            return;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        Preconditions.checkNotNull(interfaceC164497mH3);
                                        throw C0RU.createAndThrow();
                                    }

                                    @Override // p000X.InterfaceC164527mK
                                    public /* bridge */ /* synthetic */ Set Aqu() {
                                        HashSet hashSet = this.A00;
                                        if (hashSet != null) {
                                            return hashSet;
                                        }
                                        HashSet hashSet2 = new HashSet(Arrays.asList(DataSourceComposerEvent.class, TextChangedEventInternal.class, SendEditedMessageEvent.class, BackPressEvent.class, SetMessageEditEvent.class, CancelMessageEditEvent.class));
                                        this.A00 = hashSet2;
                                        return hashSet2;
                                    }

                                    @Override // p000X.InterfaceC164527mK
                                    public String BKa() {
                                        return "EditMessagePlugin";
                                    }

                                    @Override // p000X.InterfaceC164527mK
                                    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) throws ExecutionException, InterruptedException, TimeoutException {
                                        InterfaceC164497mH interfaceC164497mH2;
                                        InterfaceC164647mX interfaceC164647mX;
                                        ComposerEvent exitMessageEditEvent;
                                        if (composerEvent instanceof SetMessageEditEvent) {
                                            if (!this.A01) {
                                                this.A01 = true;
                                            }
                                            SetMessageEditEvent setMessageEditEvent = (SetMessageEditEvent) composerEvent;
                                            EBO ebo = this.A07;
                                            InterfaceC164497mH interfaceC164497mH3 = this.A04;
                                            C6BA c6ba = this.A03;
                                            C24750yX.A0G(c137236bs, 0);
                                            C18Q.A0J(1, setMessageEditEvent, interfaceC1518978u, ebo, interfaceC164497mH3);
                                            C24750yX.A0G(c6ba, 7);
                                            String strAMf = c6ba.AMf(setMessageEditEvent.A01);
                                            C24750yX.A0C(strAMf);
                                            interfaceC1518978u.Cvj(new C1509270l(setMessageEditEvent.A00, strAMf, false, true));
                                            interfaceC164497mH3.DCA();
                                            ebo.D5M(strAMf);
                                            exitMessageEditEvent = FocusTextEvent.A03;
                                        } else {
                                            if (composerEvent instanceof CancelMessageEditEvent) {
                                                if (!this.A01) {
                                                    this.A01 = true;
                                                }
                                                EBO ebo2 = this.A07;
                                                interfaceC164497mH2 = this.A04;
                                                ThreadKey threadKey4 = this.A02;
                                                C149226xN c149226xN2 = this.A05;
                                                C1509270l c1509270l = (C1509270l) InterfaceC1518978u.A00(interfaceC1518978u, C1509270l.class);
                                                C18Q.A0J(0, c137236bs, ebo2, interfaceC164497mH2, threadKey4);
                                                AbstractC93754aD.A1M(c149226xN2, c1509270l);
                                                C149226xN.A00(threadKey4, c149226xN2, c1509270l.A00, "edit_message_cancel", "long_tap", AbstractC167547sh.A00);
                                                interfaceC1518978u.Cvj(new C1509270l(null, null, false, false));
                                                ebo2.D5M("");
                                            } else {
                                                if (composerEvent instanceof TextChangedEventInternal) {
                                                    if (!this.A01) {
                                                        this.A01 = true;
                                                    }
                                                    EBO ebo3 = this.A07;
                                                    C1509270l c1509270l2 = (C1509270l) interfaceC1518978u.AW9(C1509270l.class);
                                                    C24750yX.A0G(ebo3, 2);
                                                    C24750yX.A0G(c1509270l2, 3);
                                                    boolean z = c1509270l2.A03;
                                                    if (z) {
                                                        CharSequence text = ebo3.getText();
                                                        String str2 = c1509270l2.A01;
                                                        boolean zA00 = AbstractC26585CgA.A00(str2, text);
                                                        if (zA00 != c1509270l2.A02) {
                                                            interfaceC1518978u.Cvj(new C1509270l(c1509270l2.A00, str2, zA00, z));
                                                            return;
                                                        }
                                                        return;
                                                    }
                                                    return;
                                                }
                                                if (composerEvent instanceof SendEditedMessageEvent) {
                                                    if (!this.A01) {
                                                        this.A01 = true;
                                                    }
                                                    ThreadKey threadKey5 = this.A02;
                                                    EBO ebo4 = this.A07;
                                                    interfaceC164497mH2 = this.A04;
                                                    C149226xN c149226xN3 = this.A05;
                                                    InterfaceC36410HRk interfaceC36410HRk = this.A06;
                                                    C1509270l c1509270l3 = (C1509270l) InterfaceC1518978u.A00(interfaceC1518978u, C1509270l.class);
                                                    C24750yX.A0G(c137236bs, 0);
                                                    C18Q.A0J(1, threadKey5, ebo4, interfaceC164497mH2, c149226xN3);
                                                    C24750yX.A0G(c1509270l3, 6);
                                                    if (!c1509270l3.A03 || (interfaceC164647mX = c1509270l3.A00) == null) {
                                                        return;
                                                    }
                                                    C149226xN.A00(threadKey5, c149226xN3, interfaceC164647mX, "edit_message", "long_tap", AbstractC167547sh.A00);
                                                    String strA0r = AbstractC93744aC.A0r(ebo4.getText().toString());
                                                    if (!AbstractC26585CgA.A00(c1509270l3.A01, strA0r)) {
                                                        return;
                                                    }
                                                    String strA0j = ((AbstractC187088rA) interfaceC164647mX).A0A;
                                                    if (strA0j == null) {
                                                        strA0j = AbstractC93744aC.A0j();
                                                    }
                                                    AnonymousClass813 anonymousClass813 = new AnonymousClass813();
                                                    anonymousClass813.A03("edit");
                                                    anonymousClass813.A04(AbstractC147366u7.A00(C0RG.A01));
                                                    new C29698Dwr(AwakeTimeSinceBootClock.INSTANCE.nowNanos(), 6).invoke(anonymousClass813);
                                                    int iHashCode = strA0j.hashCode();
                                                    anonymousClass813.A01(iHashCode);
                                                    AbstractC167517se.A02(c137236bs, new C1513872m(anonymousClass813));
                                                    C81A c81a = new C81A();
                                                    c81a.A01(iHashCode);
                                                    AbstractC167517se.A02(c137236bs, new C1516573r(c81a));
                                                    interfaceC164497mH2.Cuz(threadKey5, interfaceC36410HRk, interfaceC164647mX, strA0r, strA0j);
                                                    ebo4.D5M("");
                                                    ebo4.D4U(0, 0);
                                                    interfaceC1518978u.Cvj(new C1509270l(null, null, false, false));
                                                } else {
                                                    if (!(composerEvent instanceof BackPressEvent)) {
                                                        if (composerEvent instanceof DataSourceComposerEvent) {
                                                            Object obj3 = ((DataSourceComposerEvent) composerEvent).A00;
                                                            if (obj3 instanceof C60X) {
                                                                if (!this.A01) {
                                                                    this.A01 = true;
                                                                }
                                                                C24750yX.A0G((C60X) obj3, 0);
                                                                AbstractC167547sh.A00 = r1.A04.size() + 1;
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                        return;
                                                    }
                                                    if (!this.A01) {
                                                        this.A01 = true;
                                                    }
                                                    EBO ebo5 = this.A07;
                                                    InterfaceC164497mH interfaceC164497mH4 = this.A04;
                                                    C1509270l c1509270l4 = (C1509270l) interfaceC1518978u.AW9(C1509270l.class);
                                                    C24750yX.A0G(c137236bs, 0);
                                                    C24750yX.A0G(ebo5, 1);
                                                    C24750yX.A0G(interfaceC164497mH4, 2);
                                                    C24750yX.A0G(c1509270l4, 3);
                                                    if (!c1509270l4.A03) {
                                                        return;
                                                    }
                                                    ebo5.D5M("");
                                                    interfaceC164497mH4.ASj();
                                                    interfaceC1518978u.Cvj(new C1509270l(null, null, false, false));
                                                    AbstractC167517se.A00(c137236bs);
                                                    exitMessageEditEvent = new ExitMessageEditEvent();
                                                }
                                            }
                                            interfaceC164497mH2.ASj();
                                            exitMessageEditEvent = new ExitMessageEditEvent();
                                        }
                                        AbstractC167517se.A02(c137236bs, exitMessageEditEvent);
                                    }

                                    @Override // p000X.InterfaceC164527mK
                                    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
                                        if (z || this.A01) {
                                            return;
                                        }
                                        this.A01 = true;
                                    }
                                };
                            }
                            Preconditions.checkNotNull(obj2);
                            throw C0RU.createAndThrow();
                        }
                        Preconditions.checkNotNull(c146356sR);
                        throw C0RU.createAndThrow();
                    }
                    Preconditions.checkNotNull(bool);
                    throw C0RU.createAndThrow();
                }
                Preconditions.checkNotNull(c147796up);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C147786uo c147786uo = (C147786uo) obj;
                AbstractC22421AlL abstractC22421AlL4 = (AbstractC22421AlL) this.A02;
                ImmutableSet immutableSet4 = AbstractC22421AlL.A1Z;
                FbUserSession fbUserSession2 = abstractC22421AlL4.A04;
                c147786uo.A00 = fbUserSession2;
                C147796up c147796up2 = (C147796up) AbstractC165617oR.A0o(this.A01);
                c147796up = c147796up2;
                if (c147796up2 != null) {
                    c147786uo.A01 = c147796up2;
                    c147786uo.A03 = new C147806uq(fbUserSession2, (BlueServiceOperationFactory) AbstractC165617oR.A0o(this.A00), (ExecutorService) C273418w.A0D(abstractC22421AlL4.A0S), C18N.A1X(abstractC22421AlL4.A0Q(), 36323255681831023L));
                    c147786uo.A02 = abstractC22421AlL4.A0i;
                    boolean z = abstractC22421AlL4.A1E;
                    Boolean boolValueOf2 = Boolean.valueOf(z);
                    bool = boolValueOf2;
                    if (boolValueOf2 != null) {
                        c147786uo.A05 = z;
                        c147786uo.A04 = AbstractC93744aC.A0j();
                        return new C147826us(c147786uo);
                    }
                    Preconditions.checkNotNull(bool);
                    throw C0RU.createAndThrow();
                }
                Preconditions.checkNotNull(c147796up);
                throw C0RU.createAndThrow();
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C1724983t c1724983t = (C1724983t) obj;
                C24750yX.A0G(c1724983t, 0);
                Set set = C1725083v.A03;
                C149256xQ c149256xQ = (C149256xQ) this.A02;
                A09(c1724983t, c149256xQ, set, 13);
                Set set2 = C1725183w.A05;
                C0K4 c0k42 = (C0K4) this.A00;
                c1724983t.A00(set2, C22398Aky.A04(c0k42, c149256xQ, 46));
                c1724983t.A00(C83x.A04, C22398Aky.A04(c0k42, c149256xQ, 47));
                c1724983t.A00(C83y.A06, C22398Aky.A04(c0k42, c149256xQ, 48));
                A09(c1724983t, c149256xQ, C1725283z.A03, 22);
                A09(c1724983t, c149256xQ, AnonymousClass840.A03, 23);
                A09(c1724983t, c149256xQ, AnonymousClass841.A03, 24);
                A09(c1724983t, c149256xQ, AnonymousClass842.A03, 25);
                A09(c1724983t, c149256xQ, AnonymousClass843.A01, 26);
                c1724983t.A00(AnonymousClass844.A08, C22398Aky.A04(c0k42, c149256xQ, 43));
                A09(c1724983t, c149256xQ, AnonymousClass845.A04, 4);
                A09(c1724983t, c149256xQ, AnonymousClass846.A05, 5);
                A09(c1724983t, c149256xQ, AnonymousClass847.A04, 6);
                A09(c1724983t, c149256xQ, AnonymousClass848.A05, 7);
                A09(c1724983t, c149256xQ, AnonymousClass849.A03, 8);
                A09(c1724983t, c149256xQ, C21462ANq.A05, 9);
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                FbUserSession fbUserSessionAo4 = c149256xQ.Ao4();
                if (C18N.A1X(C1CO.A03(), 72343342507108213L)) {
                    arrayListA0t.add(new C21460ANo(c149256xQ.AZ5()));
                }
                Context contextAZ5 = c149256xQ.AZ5();
                LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(c149256xQ.Ao0());
                InterfaceC90084Ig interfaceC90084IgAr1 = c149256xQ.Ar1();
                EnumC93794aH enumC93794aH = (EnumC93794aH) c0k42.getValue();
                ThreadKey threadKeyBIw = c149256xQ.BIw();
                arrayListA0t.add(new C84A(contextAZ5, lifecycleScope, fbUserSessionAo4, threadKeyBIw, enumC93794aH, interfaceC90084IgAr1));
                if (C18N.A1X(C1CO.A08(), 36319136814414856L)) {
                    arrayListA0t.add(new AnonymousClass844(contextAZ5, fbUserSessionAo4, threadKeyBIw, (EnumC93794aH) c0k42.getValue()));
                }
                A09(c1724983t, arrayListA0t, C84A.A02, 10);
                A09(c1724983t, c149256xQ, C84D.A02, 11);
                A09(c1724983t, c149256xQ, C84E.A05, 12);
                A09(c1724983t, c149256xQ, C84F.A06, 14);
                A09(c1724983t, c149256xQ, C84G.A01, 15);
                A09(c1724983t, c149256xQ, C84H.A01, 16);
                A09(c1724983t, c149256xQ, C84I.A01, 17);
                A09(c1724983t, c149256xQ, C84J.A02, 18);
                c1724983t.A00(C84K.A05, C22398Aky.A04(c0k42, c149256xQ, 44));
                A09(c1724983t, c149256xQ, C84L.A04, 19);
                if (C18N.A1X(C1CO.A08(), 36319136814349319L)) {
                    A09(c1724983t, c149256xQ, C84M.A02, 20);
                }
                if (((C69K) this.A01).A00(fbUserSessionAo4)) {
                    c1724983t.A00(C30255EFg.A06, C22398Aky.A04(c0k42, c149256xQ, 45));
                }
                c1724983t.A00 = AnonymousClass016.A00(C0RG.A01, new C186528qB(new C188458uW(c149256xQ, 21), 38));
                return C0Es.A00;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22549AnT(int i, Object obj, Object obj2, Object obj3) {
        super(1);
        this.f961$t = i;
        this.A00 = obj;
        this.A01 = obj2;
        this.A02 = obj3;
    }
}
