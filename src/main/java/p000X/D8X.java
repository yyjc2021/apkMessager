package p000X;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.facebook.messaging.composer.mediaclips.avataraudiomessages.msys.data.AvatarAudioMessagePose;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.p116ui.compat.fbrelativelayout.FbRelativeLayout;
import com.facebook.widget.FbImageView;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes6.dex */
public final class D8X {
    public float A00;
    public C209609xw A01;
    public CR7 A02;
    public DLU A03;
    public C27380Ctw A04;
    public C28482DbY A05;
    public FbRelativeLayout A06;
    public InterfaceC30098E8k A07;
    public List A08;
    public boolean A09;
    public boolean A0A;

    private final void A00(int i, int i2, float f) {
        FbRelativeLayout fbRelativeLayout = this.A06;
        FbImageView fbImageView = new FbImageView(fbRelativeLayout.getContext());
        fbImageView.setImageResource(C01903.avatar_audio_message_cloud);
        fbImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        fbImageView.setAdjustViewBounds(true);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        ((ViewGroup.LayoutParams) layoutParams).width = -1;
        ((ViewGroup.LayoutParams) layoutParams).height = -2;
        layoutParams.setMargins(i, 0, (int) (this.A00 - i2), 0);
        fbImageView.setTranslationY(f);
        fbRelativeLayout.addView(fbImageView, 1, layoutParams);
        this.A08.add(fbImageView);
    }

    public static final void A01(D8X d8x) {
        boolean z = d8x.A0A;
        boolean z2 = d8x.A09;
        CLE cle = z ? z2 ? CLE.A05 : CLE.A03 : z2 ? CLE.A06 : CLE.A04;
        C27380Ctw c27380Ctw = d8x.A04;
        Iterator itA12 = AnonymousClass001.A12(c27380Ctw.A09);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            ((CSM) entryA13.getValue()).A00.setAlpha((entryA13.getKey() == cle || (entryA13.getKey() == CLE.A02 && !c27380Ctw.A0D)) ? 1.0f : 0.0f);
        }
    }

    public static final void A02(D8X d8x, AvatarAudioMessagePose avatarAudioMessagePose, boolean z) {
        ImageView imageView;
        Rect rect;
        if (avatarAudioMessagePose != null) {
            d8x.A04.A07 = avatarAudioMessagePose;
        }
        C27380Ctw c27380Ctw = d8x.A04;
        C27380Ctw.A00(c27380Ctw, null, z);
        boolean zA1P = AnonymousClass001.A1P(c27380Ctw.A07.A00, 4);
        List list = d8x.A08;
        if (!zA1P) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((View) it.next()).setVisibility(8);
            }
        } else if (list.isEmpty()) {
            float f = d8x.A00;
            float f2 = f / 3.0f;
            float f3 = (2.0f * f) / 3.0f;
            float f4 = 0.05f * f;
            float f5 = 2.0f * f4;
            d8x.A00((int) f4, (int) (f5 + f2), 0.2f * f);
            d8x.A00((int) (f3 - f5), (int) (f - f4), 0.22f * f);
            d8x.A00((int) (f2 - f4), (int) (f3 + f4), f * 0.15f);
            FbRelativeLayout fbRelativeLayout = d8x.A06;
            fbRelativeLayout.setClipChildren(false);
            fbRelativeLayout.setClipToPadding(false);
        } else {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                ((View) it2.next()).setVisibility(0);
            }
        }
        C27380Ctw c27380Ctw2 = d8x.A04;
        synchronized (c27380Ctw2.A08) {
            if (c27380Ctw2.A07.A00 == 4) {
                float f6 = d8x.A00;
                int i = (int) (f6 / 7.0f);
                int i2 = (int) (f6 / 6.0f);
                CSM csm = (CSM) c27380Ctw2.A09.get(CLE.A02);
                if (csm != null && (imageView = csm.A00) != null) {
                    int i3 = (int) f6;
                    rect = new Rect(i, i3, i3 - i2, (int) (f6 * 0.3f));
                    imageView.setClipBounds(rect);
                }
            } else {
                CSM csm2 = (CSM) c27380Ctw2.A09.get(CLE.A02);
                if (csm2 != null && (imageView = csm2.A00) != null) {
                    int i4 = (int) d8x.A00;
                    rect = new Rect(0, i4, i4, 0);
                    imageView.setClipBounds(rect);
                }
            }
        }
    }
}
