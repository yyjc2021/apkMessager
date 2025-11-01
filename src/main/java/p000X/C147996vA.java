package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.activity.event.ActivityResultEvent;
import com.facebook.xapp.messaging.composer.attachmentpreview.events.InsertAttachmentPreviewEvent;
import com.facebook.xapp.messaging.composer.attachmentpreview.events.RemoveAttachmentEvent;
import com.facebook.xapp.messaging.composer.camera.event.ActivateCameraEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.fragment.event.OnAttachFragmentEvent;
import com.facebook.xapp.messaging.composer.text.event.FocusTextEvent;
import com.facebook.xapp.messaging.composer.userflow.event.ComposeMessageUserFlowEvent;
import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;

/* renamed from: X.6vA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C147996vA implements InterfaceC164527mK {
    public C0M4 A00;
    public C0M4 A01;
    public HashSet A02;
    public boolean A03;
    public final int A04;
    public final C113775Vj A05;
    public final C147886uz A06;
    public final InterfaceC164507mI A07;
    public final String A08;

    public C147996vA(C113775Vj c113775Vj, C147886uz c147886uz, InterfaceC164507mI interfaceC164507mI, String str, int i) {
        this.A08 = str;
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf == null) {
            Preconditions.checkNotNull(numValueOf);
            throw C0RU.createAndThrow();
        }
        this.A04 = numValueOf.intValue();
        this.A05 = c113775Vj;
        this.A06 = c147886uz;
        this.A07 = interfaceC164507mI;
        this.A02 = null;
    }

    @NeverInline
    private void A00(C137236bs c137236bs) {
        if (this.A03) {
            return;
        }
        Context context = c137236bs.A00;
        this.A00 = new C271918d(context, 69434);
        this.A01 = new C271918d(context, 68504);
        this.A03 = true;
    }

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A02;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSet2 = new HashSet(Arrays.asList(OnAttachFragmentEvent.class, ActivateCameraEvent.class, ActivityResultEvent.class));
        this.A02 = hashSet2;
        return hashSet2;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "CameraPlugin";
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c5  */
    @Override // p000X.InterfaceC164527mK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) throws ExecutionException, InterruptedException, TimeoutException {
        ComposerEvent composeMessageUserFlowEvent;
        List parcelableArrayListExtra;
        Uri uri;
        if (composerEvent instanceof ActivateCameraEvent) {
            A00(c137236bs);
            InterfaceC164507mI interfaceC164507mI = this.A07;
            ActivateCameraEvent activateCameraEvent = (ActivateCameraEvent) composerEvent;
            C24750yX.A0G(c137236bs, 0);
            C24750yX.A0H(interfaceC164507mI, 1, activateCameraEvent);
            AbstractC93754aD.A1I(c137236bs, C80L.A04);
            Bundle bundleA0G = C18N.A0G();
            if (activateCameraEvent.A00) {
                bundleA0G.putBoolean(AbstractC76793hO.A00(394), true);
            }
            interfaceC164507mI.BdN(bundleA0G, c137236bs);
            return;
        }
        if (!(composerEvent instanceof ActivityResultEvent)) {
            if (composerEvent instanceof OnAttachFragmentEvent) {
                A00(c137236bs);
                OnAttachFragmentEvent onAttachFragmentEvent = (OnAttachFragmentEvent) composerEvent;
                InterfaceC164507mI interfaceC164507mI2 = this.A07;
                C24750yX.A0G(c137236bs, 0);
                C24750yX.A0G(onAttachFragmentEvent, 1);
                C24750yX.A0G(interfaceC164507mI2, 2);
                interfaceC164507mI2.C6l(onAttachFragmentEvent.A00, c137236bs);
                return;
            }
            return;
        }
        A00(c137236bs);
        C8AN c8an = (C8AN) this.A00.get();
        C8AO c8ao = (C8AO) this.A01.get();
        ActivityResultEvent activityResultEvent = (ActivityResultEvent) composerEvent;
        InterfaceC164507mI interfaceC164507mI3 = this.A07;
        C147886uz c147886uz = this.A06;
        String str = this.A08;
        C113775Vj c113775Vj = this.A05;
        int i = this.A04;
        C24750yX.A0G(c137236bs, 0);
        C18Q.A0J(1, c8an, c8ao, activityResultEvent, interfaceC164507mI3);
        AbstractC93754aD.A1M(c147886uz, str);
        if (activityResultEvent.A01 == -1 && activityResultEvent.A00 == interfaceC164507mI3.BAI()) {
            Intent intent = activityResultEvent.A02;
            if (intent == null) {
                return;
            }
            FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(c137236bs.A00);
            if (intent.hasExtra("message")) {
                Message message = (Message) intent.getParcelableExtra("message");
                if (message != null) {
                    parcelableArrayListExtra = C4IA.A01(message);
                    C24750yX.A0C(parcelableArrayListExtra);
                } else {
                    parcelableArrayListExtra = C17700kr.A00;
                }
                if (parcelableArrayListExtra.isEmpty()) {
                    C18960nH.A0G("CameraPlugin", "Got empty attachments while converting camera result to media resources");
                    return;
                }
                Bundle extras = intent.getExtras();
                Integer num = (extras == null || !extras.getBoolean(AbstractC165597oP.A00(97), false)) ? C0RG.A00 : C0RG.A01;
                String strA00 = ECE.A00(180);
                String stringExtra = intent.getStringExtra(strA00);
                String strA002 = ECE.A00(45);
                if ((C24750yX.areEqual(stringExtra, strA002) ? C0RG.A01 : C0RG.A00).intValue() == 0) {
                    ((A1J) C272118f.A01(69379)).A01(fbUserSessionA0M, c113775Vj, c137236bs, c8an, C80L.A04, str, c8ao.A00(parcelableArrayListExtra, false), C18O.A0x(C1296468p.A00, new C143026mR(num, C0RG.A00, false)), new C22611AoV(null, 40), i);
                    Iterator it = parcelableArrayListExtra.iterator();
                    while (it.hasNext()) {
                        MediaResource mediaResource = AbstractC93734aB.A0q(it).A0S;
                        if (mediaResource != null && (uri = mediaResource.A0G) != null) {
                            AbstractC167517se.A02(c137236bs, new RemoveAttachmentEvent(uri));
                        }
                    }
                    return;
                }
                AbstractC167517se.A02(c137236bs, new InsertAttachmentPreviewEvent((C24750yX.areEqual(intent.getStringExtra(strA00), strA002) ? C0RG.A01 : C0RG.A00) != C0RG.A01 ? null : (MediaResource) intent.getParcelableExtra(ECE.A00(383)), parcelableArrayListExtra));
                composeMessageUserFlowEvent = FocusTextEvent.A03;
            } else {
                if (intent.hasExtra("extra_media_items")) {
                    parcelableArrayListExtra = intent.getParcelableArrayListExtra("extra_media_items");
                    if (parcelableArrayListExtra == null) {
                    }
                    if (parcelableArrayListExtra.isEmpty()) {
                    }
                } else {
                    C18960nH.A0G("SyncMessageCameraResultResolver", "No syncMessage nor media items to adapt.");
                }
                parcelableArrayListExtra = C17700kr.A00;
                if (parcelableArrayListExtra.isEmpty()) {
                }
            }
        } else {
            composeMessageUserFlowEvent = new ComposeMessageUserFlowEvent(C80L.A04, C0RG.A01, C0RG.A00);
        }
        AbstractC167517se.A02(c137236bs, composeMessageUserFlowEvent);
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (z) {
            return;
        }
        A00(c137236bs);
    }
}
