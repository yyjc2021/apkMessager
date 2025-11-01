package p000X;

import android.graphics.Bitmap;
import android.net.Uri;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.ExifOrientation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.composer.MontageComposerFragment;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.p116ui.media.attachments.source.MediaResourceCameraPosition;
import com.facebook.p116ui.media.attachments.source.MediaResourceSendSource;
import com.google.common.util.concurrent.SettableFuture;
import redex.C$StoreFenceHelper;

/* renamed from: X.KBt, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42547KBt implements InterfaceC56122RwN {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ ThreadKey A01;
    public final /* synthetic */ C42347K4a A02;
    public final /* synthetic */ EnumC113715Vc A03;
    public final /* synthetic */ SettableFuture A04;

    public C42547KBt(FbUserSession fbUserSession, ThreadKey threadKey, C42347K4a c42347K4a, EnumC113715Vc enumC113715Vc, SettableFuture settableFuture) {
        this.A02 = c42347K4a;
        this.A00 = fbUserSession;
        this.A04 = settableFuture;
        this.A01 = threadKey;
        this.A03 = enumC113715Vc;
    }

    @Override // p000X.InterfaceC56122RwN
    public void Bp2(Uri uri, int i, int i2, int i3) {
        C42347K4a c42347K4a = this.A02;
        FbUserSession fbUserSession = this.A00;
        SettableFuture settableFuture = this.A04;
        ThreadKey threadKey = this.A01;
        C5VS c5vs = new C5VS();
        c5vs.A03(uri);
        c5vs.A04 = i;
        c5vs.A00 = i2;
        C5VO c5vo = C5VO.A03;
        c5vs.A07(c5vo);
        MediaResource mediaResourceA0p = AbstractC93734aB.A0p(c5vs);
        C42041JuR c42041JuR = c42347K4a.A07;
        C2D2 c2d2A0O = c42041JuR.A10() ? c42041JuR.A0O(mediaResourceA0p.A04, mediaResourceA0p.A00, i3) : null;
        C5VS c5vs2 = new C5VS();
        c5vs2.A08(mediaResourceA0p);
        c5vs2.A07(c5vo);
        c5vs2.A06(C5VT.A03);
        c5vs2.A04(ExifOrientation.A04);
        boolean zA10 = c42041JuR.A10();
        try {
            C40346JAp c40346JAp = (C40346JAp) c42347K4a.A05.get();
            MediaResource mediaResourceA0p2 = AbstractC93734aB.A0p(c5vs2);
            MontageComposerFragment montageComposerFragment = c42347K4a.A08;
            MediaResource mediaResource = montageComposerFragment.A0B.A0G;
            KDA kda = c42347K4a.A0B;
            KD9 kd9 = kda.A0Q;
            MediaResourceSendSource mediaResourceSendSourceA0c = AbstractC36439HSu.A0c(montageComposerFragment.A0A, kd9.A0T, kd9.A00, zA10);
            KD9 kd92 = kda.A0Q;
            settableFuture.setFuture(c40346JAp.A01(fbUserSession, c2d2A0O, threadKey, kd92.A0B(), kd92.A0P, c5vo, mediaResourceA0p2, mediaResource, AbstractC157977az.A00(kd92.A00), mediaResourceSendSourceA0c, c42347K4a.A0C.A03));
        } finally {
            C2D2.A04(c2d2A0O);
        }
    }

    @Override // p000X.InterfaceC55679Rmg
    public void BtY(Throwable th) {
        if (th == null || th.getMessage() == null) {
            C18N.A0I(this.A02.A03).DBI(C42347K4a.__redex_internal_original_name, "postcapture effect photo fail to capture");
        } else {
            C18N.A0I(this.A02.A03).softReport(C42347K4a.__redex_internal_original_name, th);
        }
    }

    @Override // p000X.InterfaceC56122RwN
    public void Btd(Bitmap bitmap) {
        EffectItem effectItem;
        InterfaceC44619Kzd interfaceC44619KzdA00;
        C42347K4a c42347K4a = this.A02;
        KDA kda = c42347K4a.A0B;
        if (!kda.A0T.A01 && (effectItem = kda.A0K.A0C) != null && effectItem.A0m && (interfaceC44619KzdA00 = KDA.A00(kda)) != null) {
            Bitmap bitmapCopy = bitmap.copy(bitmap.getConfig(), true);
            FbUserSession fbUserSession = this.A00;
            C24750yX.A0G(fbUserSession, 1);
            C6HV c6hv = c42347K4a.A08.A0A;
            KDA kda2 = c42347K4a.A0B;
            C24750yX.A0G(kda2.A0Q.A0S, 0);
            int i = kda2.A0Q.A01;
            ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_CENTER;
            J6F j6f = new J6F();
            j6f.A00 = i;
            j6f.A04 = c6hv;
            j6f.A05 = false;
            j6f.A03 = null;
            j6f.A07 = null;
            j6f.A01 = scaleType;
            j6f.A06 = false;
            j6f.A02 = fbUserSession;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            interfaceC44619KzdA00.DA7(bitmapCopy, j6f);
        }
        FbUserSession fbUserSession2 = this.A00;
        SettableFuture settableFuture = this.A04;
        ThreadKey threadKey = this.A01;
        EnumC113715Vc enumC113715Vc = this.A03;
        C2D2 c2d2A00 = HXY.A00(bitmap);
        try {
            C42041JuR c42041JuR = c42347K4a.A07;
            C2D2 c2d2A0R = c42041JuR.A10() ? c42041JuR.A0R(c2d2A00, false) : c2d2A00.A07();
            try {
                C40346JAp c40346JAp = (C40346JAp) c42347K4a.A05.get();
                KDA kda3 = c42347K4a.A0B;
                int i2 = kda3.A0Q.A00;
                MontageComposerFragment montageComposerFragment = c42347K4a.A08;
                MediaResourceSendSource mediaResourceSendSourceA0c = AbstractC36439HSu.A0c(montageComposerFragment.A0A, kda3.A0Q.A0T, i2, kda3.A0K.Ba8() || c42041JuR.A10());
                KD9 kd9 = kda3.A0Q;
                MediaResourceCameraPosition mediaResourceCameraPositionA00 = AbstractC157977az.A00(kd9.A00);
                C5VV c5vv = kd9.A0P;
                EnumC131556Ha enumC131556HaA0B = kd9.A0B();
                KD9 kd92 = kda3.A0Q;
                settableFuture.setFuture(c40346JAp.A00(fbUserSession2, c2d2A0R, threadKey, enumC131556HaA0B, c5vv, enumC113715Vc, montageComposerFragment.A0B.A0G, mediaResourceCameraPositionA00, mediaResourceSendSourceA0c, kd92.A0V, kd92.A0U, kd92.A00));
            } finally {
                C2D2.A04(c2d2A0R);
            }
        } finally {
            C2D2.A04(c2d2A00);
        }
    }
}
