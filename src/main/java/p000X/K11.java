package p000X;

import android.content.Context;
import android.graphics.Rect;
import android.net.Uri;
import android.view.ViewTreeObserver;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.media.editing.trimmer.DraweeStripView;
import com.facebook.messaging.media.editing.trimmer.VideoEditGalleryTrimmerFilmstripView;
import com.facebook.widget.text.BetterTextView;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.io.File;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class K11 implements ViewTreeObserver.OnPreDrawListener {
    public boolean A00 = false;
    public final /* synthetic */ C41919Jrk A01;

    public K11(C41919Jrk c41919Jrk) {
        this.A01 = c41919Jrk;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        BetterTextView betterTextView;
        Context context;
        int i;
        Object[] objArr;
        Object objValueOf;
        C40914JXr c40914JXr;
        int i2;
        boolean z = this.A00;
        C41919Jrk c41919Jrk = this.A01;
        if (z) {
            VideoEditGalleryTrimmerFilmstripView videoEditGalleryTrimmerFilmstripView = c41919Jrk.A0L;
            videoEditGalleryTrimmerFilmstripView.setVisibility(0);
            AbstractC36436HSr.A1C(videoEditGalleryTrimmerFilmstripView, this);
            C40756JRb c40756JRb = c41919Jrk.A0N;
            if (c40756JRb == null || !c40756JRb.A02 || c41919Jrk.A06 == 0) {
                c40914JXr = c41919Jrk.A0J;
                C41919Jrk.A02(c41919Jrk, c40914JXr.A01(0));
                i2 = (int) c41919Jrk.A06;
                int i3 = c41919Jrk.A04;
                if (i3 > 0 && i2 > i3) {
                    c41919Jrk.A0T = true;
                    c41919Jrk.A0F.A04(0, i3);
                    i2 = i3;
                }
            } else {
                c40914JXr = c41919Jrk.A0J;
                C41919Jrk.A02(c41919Jrk, c40914JXr.A01(c40756JRb.A01));
                i2 = c41919Jrk.A0N.A00;
            }
            int iA01 = c40914JXr.A01(i2);
            c41919Jrk.A0H.A00();
            VideoEditGalleryTrimmerFilmstripView videoEditGalleryTrimmerFilmstripView2 = c41919Jrk.A0G.A04;
            if (videoEditGalleryTrimmerFilmstripView2 != null) {
                videoEditGalleryTrimmerFilmstripView2.A0U(iA01);
            }
            C41919Jrk.A01(c41919Jrk);
            c41919Jrk.A05();
        } else if (c41919Jrk.A0E.getHeight() > 0) {
            this.A00 = true;
            c41919Jrk.A0L.invalidate();
            FbUserSession fbUserSession = c41919Jrk.A0C;
            K4R k4r = c41919Jrk.A0M;
            DraweeStripView draweeStripView = c41919Jrk.A0E;
            int i4 = c41919Jrk.A00;
            if (k4r.A08 == null) {
                k4r.A08 = draweeStripView;
                Preconditions.checkNotNull(draweeStripView);
                k4r.A01 = k4r.A08.getWidth();
                int height = k4r.A08.getHeight();
                k4r.A02 = height;
                k4r.A03 = (int) (height * k4r.A00);
                Preconditions.checkNotNull(k4r.A08);
                File file = new File(k4r.A0D, AbstractC10760Rg.A0V("strip-", k4r.hashCode()));
                file.mkdirs();
                int i5 = (k4r.A01 - i4) - i4;
                int i6 = k4r.A03;
                int i7 = ((i5 + i6) - 1) / i6;
                int i8 = k4r.A02;
                ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                for (int i9 = 0; i9 < i7; i9++) {
                    long j = (i9 * k4r.A04) / i7;
                    K4M k4m = new K4M();
                    k4m.A00 = j;
                    k4m.A01 = new Rect(0, 0, i6, i8);
                    String strA0Y = AbstractC10760Rg.A0Y(file.getPath(), j, File.separator);
                    k4m.A05 = strA0Y;
                    Uri uriFromFile = Uri.fromFile(AnonymousClass001.A0G(strA0Y));
                    k4m.A02 = uriFromFile;
                    InterfaceC162197iL interfaceC162197iLA0T = AbstractC36436HSr.A0T(uriFromFile);
                    k4m.A04 = interfaceC162197iLA0T;
                    k4m.A03 = interfaceC162197iLA0T;
                    builderA0x.add((Object) k4m);
                }
                ImmutableList immutableListBuild = builderA0x.build();
                if (immutableListBuild.size() >= 2) {
                    immutableListBuild.get(0);
                    C4GG it = immutableListBuild.iterator();
                    while (it.hasNext()) {
                        ((K4M) it.next()).A03 = AbstractC36436HSr.A0T(Uri.EMPTY);
                    }
                }
                int i10 = k4r.A01;
                J5Z j5z = new J5Z();
                j5z.A04 = immutableListBuild;
                j5z.A01 = i4;
                j5z.A02 = i4;
                C4GG it2 = immutableListBuild.iterator();
                int i11 = i4;
                while (it2.hasNext()) {
                    Rect rect = ((K4M) it2.next()).A01;
                    rect.left += i11;
                    int i12 = rect.right + i11;
                    rect.right = i12;
                    i11 = i12;
                }
                if (i10 > 0) {
                    j5z.A03 = i10;
                    int i13 = i10 - i4;
                    Rect rect2 = ((K4M) immutableListBuild.get(ECF.A06(immutableListBuild))).A01;
                    if (i13 > rect2.left) {
                        rect2.right = i13;
                    }
                } else {
                    j5z.A03 = i11 + i4;
                }
                j5z.A00 = (j5z.A03 - j5z.A01) - j5z.A02;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                DraweeStripView draweeStripView2 = k4r.A08;
                if (draweeStripView2.A08 != j5z) {
                    for (int i14 = 0; i14 < draweeStripView2.A00; i14++) {
                        C64U c64u = (C64U) draweeStripView2.A04.valueAt(i14);
                        c64u.A00(C5LL.A02);
                        C40909JXm c40909JXm = draweeStripView2.A05;
                        c40909JXm.A01.add(c64u);
                        if (c40909JXm.A00) {
                            C64W.A00(c64u);
                        }
                    }
                    draweeStripView2.A04.clear();
                    draweeStripView2.A00 = 0;
                    draweeStripView2.A08 = j5z;
                    draweeStripView2.A01 = j5z.A04.size();
                    draweeStripView2.setScrollX(0);
                }
                K4R.A00(k4r);
                k4r.A0B = k4r.A0C.submit(new KWV(fbUserSession, k4r, immutableListBuild));
            }
            C40914JXr c40914JXr2 = c41919Jrk.A0J;
            long j2 = (int) c41919Jrk.A06;
            DraweeStripView draweeStripView3 = c41919Jrk.A0E;
            int i15 = draweeStripView3.A08.A00;
            c40914JXr2.A02 = j2;
            c40914JXr2.A00 = i15;
            c40914JXr2.A01 = i4;
            C41686Jln c41686Jln = c41919Jrk.A0G;
            VideoEditGalleryTrimmerFilmstripView videoEditGalleryTrimmerFilmstripView3 = c41919Jrk.A0L;
            c41686Jln.A03 = draweeStripView3;
            c41686Jln.A04 = videoEditGalleryTrimmerFilmstripView3;
            c41686Jln.A02 = videoEditGalleryTrimmerFilmstripView3.A04;
            c41686Jln.A01 = videoEditGalleryTrimmerFilmstripView3.A03;
            C40292J8n c40292J8n = c41919Jrk.A0H;
            c40292J8n.A05 = videoEditGalleryTrimmerFilmstripView3;
            c40292J8n.A01 = videoEditGalleryTrimmerFilmstripView3.A02;
            c41919Jrk.A0I.A00 = draweeStripView3;
            c41919Jrk.A0B.setOnTouchListener(C41919Jrk.A00(c41919Jrk, C0RG.A00));
            c41919Jrk.A0A.setOnTouchListener(C41919Jrk.A00(c41919Jrk, C0RG.A01));
            c41919Jrk.A08.setOnTouchListener(new ViewOnTouchListenerC42254K0l(c41919Jrk, c41919Jrk.A0R));
            int i16 = c41919Jrk.A04;
            int i17 = 0;
            if (i16 > 0) {
                betterTextView = c41919Jrk.A0P;
                context = c41919Jrk.A07;
                i = 2132027633;
                objArr = new Object[1];
                objValueOf = Long.valueOf(AbstractC93734aB.A07(i16));
            } else {
                int i18 = c41919Jrk.A05;
                betterTextView = c41919Jrk.A0P;
                if (i18 <= 0) {
                    i17 = 8;
                    betterTextView.setVisibility(i17);
                    return false;
                }
                context = c41919Jrk.A07;
                i = 2132027634;
                objArr = new Object[1];
                objValueOf = Integer.valueOf(i18);
            }
            objArr[0] = objValueOf;
            betterTextView.setText(context.getString(i, objArr));
            betterTextView.setVisibility(i17);
            return false;
        }
        return false;
    }
}
