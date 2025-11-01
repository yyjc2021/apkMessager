package p000X;

import android.content.Context;
import android.content.Intent;
import android.widget.ImageView;
import androidx.viewpager.widget.ViewPager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.media.mediapicker.mediapickerenvironment.MediaPickerEnvironment;
import com.facebook.messaging.montage.composer.MontageComposerFragment;
import com.facebook.messaging.montage.composer.doodle.TextColorLayout;
import com.facebook.messaging.photos.editing.TextStylesLayout;
import com.facebook.messaging.photos.editing.layer.Layer;
import com.facebook.messaging.photos.editing.layer.TextLayer;
import com.facebook.messaging.photos.editing.model.LayerPosition;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes8.dex */
public final class KC1 implements InterfaceC44615KzZ {
    public final /* synthetic */ C37791HxX A00;

    public KC1(C37791HxX c37791HxX) {
        this.A00 = c37791HxX;
    }

    @Override // p000X.InterfaceC44615KzZ
    public void AHg(InterfaceC44533KyF interfaceC44533KyF, String[] strArr) {
        C37791HxX c37791HxX = this.A00;
        if (c37791HxX.A07 != null) {
            C40912JXp c40912JXp = (C40912JXp) c37791HxX.A09.get();
            FbUserSession fbUserSession = c37791HxX.A00;
            AnonymousClass066.A00(fbUserSession);
            String str = c37791HxX.A07;
            C24750yX.A0I(fbUserSession, str);
            if (c40912JXp.A01.A00(fbUserSession)) {
                return;
            }
            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c40912JXp.A00), "msg_media_picker_permission_screen_did_show");
            if (c62112rgA0A.isSampled()) {
                AbstractC36437HSs.A1O(c62112rgA0A, str);
            }
        }
    }

    @Override // p000X.InterfaceC44615KzZ
    public void BnC() {
        C22367AkT c22367AkTA0G;
        C41976Jt4 c41976Jt4 = this.A00.A05;
        if (c41976Jt4 == null || (c22367AkTA0G = C18O.A0G()) == null) {
            return;
        }
        C272118f.A01(67762);
        C42349K4c c42349K4c = c41976Jt4.A00;
        CallerContext callerContext = C42349K4c.A1j;
        FbUserSession fbUserSession = c42349K4c.A06;
        boolean zA1X = C18N.A1X(C1CO.A0B(fbUserSession, 0), 36321052387198174L);
        Context context = c42349K4c.A01;
        C0X0 childFragmentManager = c42349K4c.A1D.getChildFragmentManager();
        CKZ ckz = CKZ.A0O;
        if (zA1X) {
            c22367AkTA0G.A09(context, childFragmentManager, fbUserSession, null, ckz, c42349K4c.A1b, new C43229KbG(c41976Jt4, 5));
        } else {
            c22367AkTA0G.A0A(context, childFragmentManager, null, null, ckz, null, c42349K4c.A1b, new C43229KbG(c41976Jt4, 6), false, false);
        }
    }

    @Override // p000X.InterfaceC44615KzZ
    public void Bss() {
        C41976Jt4 c41976Jt4 = this.A00.A05;
        if (c41976Jt4 != null) {
            C42349K4c c42349K4c = c41976Jt4.A00;
            CallerContext callerContext = C42349K4c.A1j;
            C41977Jt8 c41977Jt8 = c42349K4c.A1G;
            if (c41977Jt8 != null) {
                c41977Jt8.A08(C6HZ.A02, true);
                ((C40913JXq) c42349K4c.A0E.get()).A00(c42349K4c.A1D.A0A, c42349K4c.A1b, "tap_camera_base_or_button_action");
            }
        }
    }

    @Override // p000X.InterfaceC44615KzZ
    public void Byr() {
        C41976Jt4 c41976Jt4 = this.A00.A05;
        if (c41976Jt4 != null) {
            AbstractC272018e.A05(83302);
            C42349K4c c42349K4c = c41976Jt4.A00;
            CallerContext callerContext = C42349K4c.A1j;
            FbUserSession fbUserSession = c42349K4c.A06;
            Context context = c42349K4c.A01;
            MontageComposerFragment montageComposerFragment = c42349K4c.A1D;
            D1E.A00(context, montageComposerFragment.getChildFragmentManager(), montageComposerFragment.getViewLifecycleOwner(), fbUserSession, montageComposerFragment.A0B.A05, null, new C43229KbG(c41976Jt4, 4), true);
        }
    }

    @Override // p000X.InterfaceC44615KzZ
    public void C48(Intent intent) {
        C37791HxX c37791HxX = this.A00;
        if (c37791HxX.A05 != null) {
            AbstractC10200Or.A05(intent, c37791HxX, 1);
        }
    }

    @Override // p000X.InterfaceC44615KzZ
    public void C6b() {
    }

    @Override // p000X.InterfaceC44615KzZ
    public void C6c() {
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
    @Override // p000X.InterfaceC44615KzZ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CAZ(MediaResource mediaResource) {
        C5VO c5vo;
        C5VO c5vo2;
        C41976Jt4 c41976Jt4 = this.A00.A05;
        if (c41976Jt4 == null || mediaResource == null) {
            return;
        }
        C42349K4c c42349K4c = c41976Jt4.A00;
        CallerContext callerContext = C42349K4c.A1j;
        KDA kda = c42349K4c.A1L;
        Set set = kda.A0P.A0C;
        if ((set instanceof Collection) && set.isEmpty()) {
            kda.A0P.A0C.add(mediaResource);
            c5vo = C5VO.A0I;
            c5vo2 = mediaResource.A0R;
            if (!c5vo.equals(c5vo2)) {
                boolean zA08 = C6HV.A00.A08(c42349K4c.A1D.A0A);
                FbUserSession fbUserSession = c42349K4c.A06;
                C24750yX.A0G(fbUserSession, 2);
                KD6 kd6 = kda.A0P;
                C273418w.A0G(kd6.A02);
                ((JYD) C273418w.A0D(kd6.A03)).A01(fbUserSession, new KCE(fbUserSession, C273518x.A00(114875), kd6, mediaResource, zA08), mediaResource, false);
            }
        } else {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                MediaResource mediaResourceA0q = AbstractC93734aB.A0q(it);
                if (C24750yX.areEqual(mediaResource.A0G, mediaResourceA0q != null ? mediaResourceA0q.A0G : null) && mediaResource.A0R == mediaResourceA0q.A0R) {
                    kda.A0P.A02(mediaResource);
                    break;
                }
            }
            kda.A0P.A0C.add(mediaResource);
            c5vo = C5VO.A0I;
            c5vo2 = mediaResource.A0R;
            if (!c5vo.equals(c5vo2) || C5VO.A07.equals(c5vo2)) {
                boolean zA082 = C6HV.A00.A08(c42349K4c.A1D.A0A);
                FbUserSession fbUserSession2 = c42349K4c.A06;
                C24750yX.A0G(fbUserSession2, 2);
                KD6 kd62 = kda.A0P;
                C273418w.A0G(kd62.A02);
                ((JYD) C273418w.A0D(kd62.A03)).A01(fbUserSession2, new KCE(fbUserSession2, C273518x.A00(114875), kd62, mediaResource, zA082), mediaResource, false);
            }
        }
        C41976Jt4.A01(c41976Jt4, mediaResource);
        c41976Jt4.A06(!kda.A0P.A0C.isEmpty());
    }

    @Override // p000X.InterfaceC44615KzZ
    public void CEO(Boolean bool) {
        C41976Jt4 c41976Jt4 = this.A00.A05;
        if (c41976Jt4 != null) {
            boolean zBooleanValue = bool.booleanValue();
            C42349K4c c42349K4c = c41976Jt4.A00;
            CallerContext callerContext = C42349K4c.A1j;
            c42349K4c.A1L.A0L.A02 = zBooleanValue;
        }
    }

    @Override // p000X.InterfaceC44615KzZ
    public void CEP(Boolean bool) {
        C41976Jt4 c41976Jt4 = this.A00.A05;
        if (c41976Jt4 != null) {
            boolean zBooleanValue = bool.booleanValue();
            C42349K4c c42349K4c = c41976Jt4.A00;
            CallerContext callerContext = C42349K4c.A1j;
            c42349K4c.A1L.A0L.A00 = zBooleanValue;
        }
    }

    @Override // p000X.InterfaceC44615KzZ
    public void CO8(MediaResource mediaResource, String str) {
        C41976Jt4 c41976Jt4 = this.A00.A05;
        if (c41976Jt4 != null) {
            TextLayer textLayer = new TextLayer();
            textLayer.A0C(str);
            textLayer.A0B(0.0f, 0.0f, 40.0f);
            C42349K4c c42349K4c = c41976Jt4.A00;
            CallerContext callerContext = C42349K4c.A1j;
            c42349K4c.A0U.get();
            if (C18N.A1X(AbstractC93734aB.A0o(c42349K4c.A06, 0), 72340400454636416L)) {
                C42041JuR c42041JuR = c42349K4c.A11;
                LayerPosition layerPositionA00 = C41976Jt4.A00(c41976Jt4);
                textLayer.A03(true);
                int iA0H = c42041JuR.A0o.A0H();
                int iA0G = c42041JuR.A0o.A0G();
                if (iA0H != 0 && iA0G != 0) {
                    ((Layer) textLayer).A0A = layerPositionA00;
                }
                c42041JuR.A0n.A05(textLayer);
                c42041JuR.A0r = textLayer;
                TextStylesLayout textStylesLayout = c42041JuR.A0p;
                if (textStylesLayout != null) {
                    int i = textLayer.A05;
                    TextColorLayout textColorLayout = textStylesLayout.A05;
                    C37621Htu c37621Htu = textColorLayout.A02;
                    if (c37621Htu != null) {
                        c37621Htu.A0J(i);
                    }
                    ViewPager viewPager = textColorLayout.A01;
                    if (viewPager != null) {
                        viewPager.A0S(0, true);
                    }
                }
                c42041JuR.A0h();
            } else {
                ((Layer) textLayer).A0A = C41976Jt4.A00(c41976Jt4);
                c42349K4c.A11.A0u(ImmutableList.m411of((Object) textLayer), true);
            }
            C40820JTw c40820JTw = new C40820JTw();
            c40820JTw.A03 = ImageView.ScaleType.FIT_CENTER;
            c42349K4c.A0Z(new C40821JTx(c40820JTw), mediaResource, 9);
        }
    }

    @Override // p000X.InterfaceC44615KzZ
    public void CTE() {
        C41976Jt4 c41976Jt4 = this.A00.A05;
        if (c41976Jt4 != null) {
            c41976Jt4.A06(false);
        }
    }

    @Override // p000X.InterfaceC44615KzZ
    public void CUe(C40821JTx c40821JTx, MediaResource mediaResource) {
        MediaPickerEnvironment mediaPickerEnvironment;
        C37791HxX c37791HxX = this.A00;
        C41976Jt4 c41976Jt4 = c37791HxX.A05;
        if (c41976Jt4 == null || mediaResource == null || (mediaPickerEnvironment = c37791HxX.A02) == null) {
            return;
        }
        c41976Jt4.A05(c40821JTx, mediaResource, mediaPickerEnvironment.A0I);
    }

    @Override // p000X.InterfaceC44615KzZ
    public void CZQ() {
        C41976Jt4 c41976Jt4 = this.A00.A05;
        if (c41976Jt4 != null) {
            c41976Jt4.A04();
        }
    }
}
