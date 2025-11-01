package com.facebook.messaging.threadview.attachment.image;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.attachments.ImageAttachmentUris;
import com.facebook.messaging.model.messages.Message;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC156107Tw;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165647oU;
import p000X.AbstractC177898Xk;
import p000X.AbstractC272018e;
import p000X.AbstractC53412Zr;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C0CS;
import p000X.C0DE;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C113465Tw;
import p000X.C177868Xh;
import p000X.C183388k3;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18O;
import p000X.C1BN;
import p000X.C1E5;
import p000X.C1E6;
import p000X.C1RC;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C27791Ba;
import p000X.C28231Dh;
import p000X.C2A6;
import p000X.C2A7;
import p000X.C2C8;
import p000X.C2CA;
import p000X.C2CD;
import p000X.C2F8;
import p000X.C31041Qx;
import p000X.C37113Hik;
import p000X.C53G;
import p000X.C5R1;
import p000X.C78303kQ;
import p000X.C7n7;
import p000X.C83343tv;
import p000X.C8VT;
import p000X.C8k5;
import p000X.C8k6;
import p000X.ECG;
import p000X.ECK;
import p000X.EDM;
import p000X.G1B;
import p000X.H8U;
import p000X.HGL;
import p000X.HTS;
import p000X.InterfaceC84623wX;

/* loaded from: classes7.dex */
public final class ThreadViewImageAttachmentView extends HTS implements CallerContextable {
    public static final CallerContext A0Q = CallerContext.A0A(ThreadViewImageAttachmentView.class, "photo_thread_view", "photo_thread_view");
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public LayoutInflater A09;
    public C0M4 A0A;
    public C8k6 A0B;
    public Message A0C;
    public C113465Tw A0D;
    public C37113Hik A0E;
    public ImmutableList A0F;
    public List A0G;
    public Executor A0H;
    public Point[] A0I;
    public final SparseArray A0J;
    public final C83343tv A0K;
    public final C183388k3 A0L;
    public final C5R1 A0M;
    public final C177868Xh A0N;
    public final C2A6 A0O;
    public final C2A7 A0P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThreadViewImageAttachmentView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A0J = new SparseArray();
        this.A0K = (C83343tv) C272118f.A01(32879);
        this.A0M = (C5R1) C272118f.A01(66644);
        this.A0P = (C2A7) C272118f.A01(16759);
        this.A0N = (C177868Xh) C272118f.A01(66530);
        this.A0L = (C183388k3) C272118f.A01(66543);
        this.A0O = (C2A6) C272118f.A01(16758);
        this.A09 = (LayoutInflater) C28231Dh.A01(context, 131212);
        this.A0H = AbstractC93734aB.A1F(16440);
        this.A0D = (C113465Tw) AbstractC272018e.A05(49282);
        this.A0A = C27791Ba.A00(context, 66660);
        this.A01 = C0CS.A00(context, 1.0f);
        C5R1 c5r1 = this.A0M;
        this.A08 = c5r1.A06();
        this.A05 = c5r1.A05();
        this.A02 = c5r1.A02();
        this.A04 = c5r1.A04();
        this.A03 = c5r1.A03();
        C37113Hik c37113Hik = new C37113Hik();
        this.A0E = c37113Hik;
        Resources resources = getResources();
        float dimensionPixelSize = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19002f);
        Paint paint = c37113Hik.A00;
        if (dimensionPixelSize != paint.getStrokeWidth()) {
            paint.setStrokeWidth(dimensionPixelSize);
            c37113Hik.invalidateSelf();
        }
        C37113Hik c37113Hik2 = this.A0E;
        C24750yX.A0F(c37113Hik2);
        float dimensionPixelSize2 = resources.getDimensionPixelSize(2132344832);
        c37113Hik2.A02(dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2);
    }

    private final Point A00(int i, int i2) {
        int i3;
        int iMin;
        int i4;
        int i5;
        ImmutableList immutableList = this.A0F;
        C24750yX.A0F(immutableList);
        ImageAttachmentData imageAttachmentData = (ImageAttachmentData) C18N.A0p(immutableList);
        int i6 = imageAttachmentData.A03;
        Integer num = (i6 <= 0 || (i5 = imageAttachmentData.A02) <= 0) ? C0RG.A0N : i6 == i5 ? C0RG.A0C : i6 < i5 ? C0RG.A01 : C0RG.A00;
        C24750yX.A0C(num);
        int i7 = this.A03;
        int iMin2 = Math.min(i7, i);
        if (num == C0RG.A01 || num == C0RG.A0C) {
            i3 = this.A04;
        } else {
            if (num != C0RG.A00) {
                iMin = Math.min(i7, i2);
                if (i6 > 0 || (i4 = imageAttachmentData.A02) <= 0) {
                    return new Point(iMin2, iMin);
                }
                float f = i4;
                float f2 = iMin / f;
                float f3 = iMin2;
                float f4 = i6;
                float fMin = Math.min(f3 / f4, f2);
                if (imageAttachmentData.A0J) {
                    fMin = Math.min(fMin, 1.0f);
                }
                int i8 = (int) (f4 * fMin);
                int i9 = (int) (f * fMin);
                int suggestedMinimumWidth = getSuggestedMinimumWidth();
                float f5 = suggestedMinimumWidth / i8;
                if (suggestedMinimumWidth > i8 && f5 < f2) {
                    i9 = (int) (i9 * f5);
                    i8 = suggestedMinimumWidth;
                }
                return new Point(i8, i9);
            }
            i3 = this.A02;
        }
        iMin = Math.min(i3, i2);
        if (i6 > 0) {
        }
        return new Point(iMin2, iMin);
    }

    private final C78303kQ A01(Point point) {
        int i;
        int i2 = point.x;
        if (i2 > 0 && (i = point.y) > 0) {
            return new C78303kQ(i2, i, 2048.0f, 0.6666667f);
        }
        C18960nH.A0P("t8978355", "Attachment image height or image width is <= 0. Width=%d, Height=%d, NumOfAttachments=%d", C18O.A1a(Integer.valueOf(i2), Integer.valueOf(point.y), ECK.A03(this)));
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:155:0x01b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A02(FbUserSession fbUserSession, int i) throws Resources.NotFoundException {
        Uri uriA06;
        ImageView imageView;
        C1RC c1rcA01;
        String str;
        int iMax;
        int i2;
        int i3;
        View childAt = getChildAt(i);
        C24750yX.A0C(childAt);
        if (childAt instanceof ThreadViewImageDraweeContainer) {
            ImmutableList immutableList = this.A0F;
            C24750yX.A0F(immutableList);
            ImageAttachmentData imageAttachmentData = (ImageAttachmentData) AbstractC93744aC.A0g(immutableList, i);
            Point[] pointArr = this.A0I;
            C24750yX.A0F(pointArr);
            Point point = pointArr[i];
            if (point == null) {
                throw AnonymousClass001.A0O();
            }
            G1B g1b = new G1B();
            MediaResource mediaResource = imageAttachmentData.A09;
            if (mediaResource != null) {
                List list = g1b.A01;
                C2F8 c2f8A01 = C2F8.A01(mediaResource.A0G);
                C24750yX.A0F(c2f8A01);
                c2f8A01.A06 = A01(point);
                list.add(c2f8A01.A04());
                MediaResource mediaResource2 = mediaResource.A0S;
                if (mediaResource2 != null) {
                    List list2 = g1b.A01;
                    C2F8 c2f8A012 = C2F8.A01(mediaResource2.A0G);
                    C24750yX.A0F(c2f8A012);
                    c2f8A012.A06 = A01(point);
                    list2.add(c2f8A012.A04());
                }
            }
            int iA03 = ECK.A03(this);
            ImageAttachmentUris imageAttachmentUris = imageAttachmentData.A06;
            Uri uriA00 = AbstractC156107Tw.A00(imageAttachmentUris, iA03);
            Uri uriA002 = AbstractC156107Tw.A00(imageAttachmentData.A05, iA03);
            if (uriA002 != null) {
                if (imageAttachmentData.A07 == C8VT.MP4) {
                    uriA002 = uriA00;
                }
                if (uriA002 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C2F8 c2f8A013 = C2F8.A01(uriA002);
                C24750yX.A0F(c2f8A013);
                C2CA c2ca = new C2CA();
                c2ca.A08 = true;
                c2f8A013.A04 = new C2C8(c2ca);
                c2f8A013.A06 = A01(point);
                C2CD c2cdA04 = c2f8A013.A04();
                List list3 = g1b.A01;
                C24750yX.A0F(c2cdA04);
                list3.add(c2cdA04);
                if (uriA00 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C2F8 c2f8A014 = C2F8.A01(uriA00);
                C24750yX.A0F(c2f8A014);
                c2f8A014.A06 = A01(point);
                g1b.A00 = c2f8A014.A04();
            } else if (uriA00 != null) {
                List list4 = g1b.A01;
                C2F8 c2f8A015 = C2F8.A01(uriA00);
                C24750yX.A0F(c2f8A015);
                c2f8A015.A06 = A01(point);
                list4.add(c2f8A015.A04());
            }
            List list5 = g1b.A01;
            Uri uri = imageAttachmentUris.A05;
            if (uri != null) {
                ImmutableList immutableList2 = this.A0F;
                C24750yX.A0F(immutableList2);
                immutableList2.size();
                int i4 = imageAttachmentData.A03;
                if (i4 <= 0 || (i3 = imageAttachmentData.A02) <= 0) {
                    iMax = (int) (Math.max(point.x, point.y) * 1.5d);
                } else {
                    if (i4 > i3) {
                        iMax = point.y;
                        i2 = (int) (iMax * (i4 / i3));
                    } else if (i4 < i3) {
                        float f = i3 / i4;
                        i2 = point.x;
                        iMax = (int) (i2 * f);
                    } else {
                        iMax = Math.max(point.x, point.y);
                    }
                    Uri.Builder builderBuildUpon = uri.buildUpon();
                    builderBuildUpon.appendQueryParameter("preview", ConstantsKt.CAMERA_ID_BACK);
                    builderBuildUpon.appendQueryParameter("max_height", String.valueOf(iMax));
                    builderBuildUpon.appendQueryParameter("max_width", String.valueOf(i2));
                    uriA06 = ECG.A06(builderBuildUpon);
                }
                i2 = iMax;
                Uri.Builder builderBuildUpon2 = uri.buildUpon();
                builderBuildUpon2.appendQueryParameter("preview", ConstantsKt.CAMERA_ID_BACK);
                builderBuildUpon2.appendQueryParameter("max_height", String.valueOf(iMax));
                builderBuildUpon2.appendQueryParameter("max_width", String.valueOf(i2));
                uriA06 = ECG.A06(builderBuildUpon2);
            } else {
                uriA06 = imageAttachmentUris.A02;
                C24750yX.A0B(uriA06);
            }
            C2F8 c2f8A016 = C2F8.A01(uriA06);
            C24750yX.A0F(c2f8A016);
            c2f8A016.A06 = A01(point);
            list5.add(c2f8A016.A04());
            ImmutableList immutableList3 = this.A0F;
            C24750yX.A0F(immutableList3);
            immutableList3.get(i);
            C2CD c2cdA00 = null;
            C2CD c2cd = (C2CD) AbstractC53412Zr.A09(g1b.A01, null);
            SparseArray sparseArray = this.A0J;
            C2CD c2cd2 = (C2CD) sparseArray.get(i);
            if (c2cd2 != null ? !(c2cd != null && C24750yX.areEqual(c2cd2.A05, c2cd.A05) && C24750yX.areEqual(c2cd2.A09, c2cd.A09)) : c2cd != null) {
                sparseArray.put(i, c2cd);
                View childAt2 = getChildAt(i);
                C24750yX.A0K(childAt2, "null cannot be cast to non-null type com.facebook.messaging.threadview.attachment.image.ThreadViewImageDraweeContainer");
                imageView = ((ThreadViewImageDraweeContainer) childAt2).A00;
                if (imageView == null) {
                    Context context = getContext();
                    ColorDrawable colorDrawable = new ColorDrawable(context.getColor(C01872._name_removed__res_0x7f1800de));
                    Drawable drawable = getResources().getDrawable(C01903.orca_thread_view_image_darken_pressed_state);
                    C37113Hik c37113Hik = this.A0E;
                    if (c37113Hik != null) {
                        drawable = new LayerDrawable(new Drawable[]{drawable, c37113Hik});
                    }
                    if (this.A0B == null) {
                        C113465Tw c113465Tw = this.A0D;
                        if (c113465Tw == null) {
                            str = "springSystem";
                        } else {
                            this.A0B = AbstractC177898Xk.A00(context, c113465Tw, -1);
                        }
                    }
                    int iA01 = C0DE.A01(context, R.attr._name_removed__res_0x7f040a24, -1);
                    C8k6 c8k6 = this.A0B;
                    C24750yX.A0F(c8k6);
                    c8k6.A01 = iA01;
                    c8k6.invalidateSelf();
                    C8k6 c8k62 = this.A0B;
                    C53G c53gA0E = AbstractC165607oQ.A0E();
                    c53gA0E.A01 = MapboxConstants.ANIMATION_DURATION;
                    InterfaceC84623wX interfaceC84623wX = InterfaceC84623wX.A01;
                    c53gA0E.A08(colorDrawable, interfaceC84623wX);
                    c53gA0E.A01(interfaceC84623wX);
                    c53gA0E.A06(drawable);
                    c53gA0E.A0C = c8k62;
                    c53gA0E.A0J = true;
                    if (ECK.A0S(this, i).A0E != null) {
                        String str2 = ECK.A0S(this, i).A0E;
                        C24750yX.A0F(str2);
                        C24750yX.A0F(this.A0C);
                        ImmutableList immutableList4 = this.A0F;
                        C24750yX.A0F(immutableList4);
                        immutableList4.get(i);
                        C1E6.A0E(EDM.A00(c53gA0E, 78), this.A0N.A00(fbUserSession, str2, ECK.A0S(this, i).A03 / ECK.A0S(this, i).A02), this.A0H);
                    }
                    synchronized (g1b) {
                        if (i < ECK.A03(this) && ECK.A0S(this, i).A0C != null) {
                            C0M4 c0m4 = this.A0A;
                            if (c0m4 == null) {
                                C24750yX.A0O("mediaDownloadServiceHandlerLazy");
                                throw C0RU.createAndThrow();
                            }
                            File fileA07 = ((C8k5) c0m4.get()).A07(C0RG.A00, ECK.A0S(this, i).A0C);
                            if (fileA07 != null) {
                                Uri uriFromFile = Uri.fromFile(fileA07);
                                ImmutableList immutableList5 = this.A0F;
                                C24750yX.A0F(immutableList5);
                                immutableList5.get(i);
                                c2cdA00 = C2CD.A00(uriFromFile);
                            }
                        }
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        Iterator it = g1b.A01.iterator();
                        while (it.hasNext()) {
                            arrayListA0t.add(this.A0L.A03(fbUserSession, A0Q, (C2CD) it.next(), ECK.A0S(this, i).A0C));
                        }
                        ListenableFuture listenableFutureA03 = this.A0L.A03(fbUserSession, A0Q, g1b.A00, ECK.A0S(this, i).A0C);
                        arrayListA0t.add(listenableFutureA03);
                        c1rcA01 = new C31041Qx(ImmutableList.copyOf((Iterable) arrayListA0t), true).A01(new HGL(6, c2cdA00, listenableFutureA03, arrayListA0t, g1b), C1E5.A01);
                    }
                    List list6 = this.A0G;
                    C24750yX.A0F(list6);
                    list6.add(c1rcA01);
                    C1E6.A0E(new H8U(i, 2, imageView, fbUserSession, c53gA0E, this), c1rcA01, this.A0H);
                    return;
                }
                str = "imageView";
            } else {
                View childAt3 = getChildAt(i);
                C24750yX.A0K(childAt3, "null cannot be cast to non-null type com.facebook.messaging.threadview.attachment.image.ThreadViewImageDraweeContainer");
                ImageView imageView2 = ((ThreadViewImageDraweeContainer) childAt3).A00;
                if (imageView2 != null) {
                    if (imageView2.getDrawable() instanceof C7n7) {
                        return;
                    }
                    sparseArray.put(i, c2cd);
                    View childAt22 = getChildAt(i);
                    C24750yX.A0K(childAt22, "null cannot be cast to non-null type com.facebook.messaging.threadview.attachment.image.ThreadViewImageDraweeContainer");
                    imageView = ((ThreadViewImageDraweeContainer) childAt22).A00;
                    if (imageView == null) {
                    }
                }
                str = "imageView";
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A03(FbUserSession fbUserSession, ThreadViewImageAttachmentView threadViewImageAttachmentView) throws Resources.NotFoundException {
        int i;
        int i2;
        C37113Hik c37113Hik = threadViewImageAttachmentView.A0E;
        if (c37113Hik != null) {
            if (ECK.A03(threadViewImageAttachmentView) == 1) {
                i2 = 0;
                i = 0;
            } else {
                Message message = threadViewImageAttachmentView.A0C;
                C24750yX.A0F(message);
                i = C2A7.A0H(message) ? -1381654 : -1;
                i2 = 335544320;
            }
            Paint paint = c37113Hik.A00;
            if (i2 != paint.getColor()) {
                paint.setColor(i2);
                c37113Hik.invalidateSelf();
            }
            Paint paint2 = c37113Hik.A02;
            if (i != paint2.getColor()) {
                paint2.setColor(i);
                c37113Hik.invalidateSelf();
            }
        }
        threadViewImageAttachmentView.A0I = threadViewImageAttachmentView.A04();
        int i3 = 0;
        int i4 = 0;
        while (i4 < ECK.A03(threadViewImageAttachmentView)) {
            if (i4 < threadViewImageAttachmentView.getChildCount()) {
                View childAt = threadViewImageAttachmentView.getChildAt(i4);
                C24750yX.A0C(childAt);
                if (childAt instanceof ThreadViewImageDraweeContainer) {
                    continue;
                } else {
                    LayoutInflater layoutInflater = threadViewImageAttachmentView.A09;
                    if (layoutInflater == null) {
                        C24750yX.A0O("layoutInflater");
                        throw C0RU.createAndThrow();
                    }
                    View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e046d, (ViewGroup) threadViewImageAttachmentView, false);
                    C24750yX.A0K(viewInflate, "null cannot be cast to non-null type com.facebook.messaging.threadview.attachment.image.ThreadViewImageDraweeContainer");
                    viewInflate.setClickable(true);
                    threadViewImageAttachmentView.addView(viewInflate, i4);
                }
            }
            i4++;
        }
        threadViewImageAttachmentView.A00 = Math.max(i4, threadViewImageAttachmentView.A00);
        while (i3 < threadViewImageAttachmentView.A00 && i3 < ECK.A03(threadViewImageAttachmentView)) {
            threadViewImageAttachmentView.A02(fbUserSession, i3);
            View childAt2 = threadViewImageAttachmentView.getChildAt(i3);
            C24750yX.A0C(childAt2);
            childAt2.setVisibility(0);
            i3++;
        }
        while (i3 < threadViewImageAttachmentView.A00) {
            View childAt3 = threadViewImageAttachmentView.getChildAt(i3);
            C24750yX.A0C(childAt3);
            childAt3.setVisibility(8);
            i3++;
        }
        threadViewImageAttachmentView.requestLayout();
    }

    private final Point[] A04() {
        int i;
        Point point;
        int iA03 = ECK.A03(this);
        Point[] pointArr = new Point[iA03];
        for (int i2 = 0; i2 < iA03; i2++) {
            if (iA03 == 2 || iA03 == 4) {
                i = this.A08;
            } else if (iA03 >= 3) {
                i = this.A05;
            } else {
                point = A00(Integer.MAX_VALUE, Integer.MAX_VALUE);
                pointArr[i2] = point;
            }
            point = new Point(i, i);
            pointArr[i2] = point;
        }
        return pointArr;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(1870905006);
        super.onDetachedFromWindow();
        List list = this.A0G;
        if (list != null && !list.isEmpty()) {
            List<Future> list2 = this.A0G;
            C24750yX.A0F(list2);
            for (Future future : list2) {
                if (future != null && !future.isDone()) {
                    future.cancel(false);
                }
            }
            List list3 = this.A0G;
            C24750yX.A0F(list3);
            list3.clear();
        }
        C0DX.A0C(-378083742, iA06);
    }

    @Override // p000X.HTS, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int iA03 = ECK.A03(this);
        if (iA03 == 1) {
            View childAt = getChildAt(0);
            C24750yX.A0C(childAt);
            ImageAttachmentData imageAttachmentDataA0S = ECK.A0S(this, 0);
            int i8 = imageAttachmentDataA0S.A03;
            Integer num = (i8 <= 0 || (i7 = imageAttachmentDataA0S.A02) <= 0) ? C0RG.A0N : i8 == i7 ? C0RG.A0C : i8 < i7 ? C0RG.A01 : C0RG.A00;
            C24750yX.A0C(num);
            if (num == C0RG.A01 || num == C0RG.A0C || num == C0RG.A0N) {
                i5 = this.A07;
                i6 = this.A04;
            } else {
                if (num != C0RG.A00) {
                    return;
                }
                i5 = this.A07;
                i6 = this.A02;
            }
            childAt.layout(0, 0, i5, Math.min(i6, this.A06));
            return;
        }
        int i9 = i3 - i;
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < iA03 && i9 >= ECK.A0D(this, i12).x; i12++) {
            View childAt2 = getChildAt(i12);
            C24750yX.A0C(childAt2);
            childAt2.layout(i10, i11, ECK.A0D(this, i12).x + i10, i2 + i11 + ECK.A0D(this, i12).y);
            int i13 = ECK.A0D(this, i12).x;
            int i14 = this.A01;
            i10 += i13 + i14;
            i9 -= ECK.A0D(this, i12).x + i14;
            if (i9 < ECK.A0D(this, i12).x) {
                i9 = i9;
                i11 += ECK.A0D(this, i12).y + i14;
                i10 = 0;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00e9  */
    @Override // p000X.HTS, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i, int i2) throws Resources.NotFoundException {
        int i3;
        int i4;
        int i5;
        int iMax = Math.max(Integer.MAX_VALUE, getSuggestedMinimumHeight());
        int iResolveSize = View.resolveSize(Math.max(Integer.MAX_VALUE, getSuggestedMinimumWidth()), i);
        int iResolveSize2 = View.resolveSize(iMax, i2);
        int iA03 = ECK.A03(this);
        FbUserSession fbUserSessionA02 = C1BN.A02();
        if (iA03 == 2 || iA03 == 4) {
            int i6 = (iResolveSize - this.A01) / 2;
            int i7 = this.A08;
            int iMin = Math.min(i6, i7);
            if (iMin < i7) {
                this.A08 = iMin;
                this.A0I = A04();
                for (i5 = 0; i5 < this.A00 && i5 < ECK.A03(this); i5++) {
                    A02(fbUserSessionA02, i5);
                }
                break;
            }
            if (iA03 != 2) {
                if (iA03 == 4) {
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.A05, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
                    int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(this.A05, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
                    int iA032 = ECK.A03(this);
                    int iCeil = (int) Math.ceil(ECK.A03(this) / 3.0d);
                    for (int i8 = 0; i8 < iA032; i8++) {
                        View childAt = getChildAt(i8);
                        C24750yX.A0C(childAt);
                        measureChild(childAt, iMakeMeasureSpec, iMakeMeasureSpec2);
                    }
                    int i9 = this.A05 * iCeil;
                    int i10 = this.A01;
                    this.A06 = View.resolveSize(i9 + ((iCeil - 1) * i10), i2);
                    i3 = this.A05 * 3;
                    i4 = i10 * 2;
                } else {
                    int iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(this.A08, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
                    int iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(this.A08, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
                    int iA033 = ECK.A03(this);
                    for (int i11 = 0; i11 < iA033; i11++) {
                        View childAt2 = getChildAt(i11);
                        C24750yX.A0C(childAt2);
                        measureChild(childAt2, iMakeMeasureSpec3, iMakeMeasureSpec4);
                    }
                    int i12 = iA033 == 4 ? 2 : 1;
                    int i13 = this.A08 * i12;
                    i4 = this.A01;
                    this.A06 = View.resolveSize(i13 + ((i12 - 1) * i4), i2);
                    i3 = this.A08 * 2;
                }
                this.A07 = View.resolveSize(i3 + i4, i);
            }
        } else if (iA03 >= 3) {
            int i14 = (iResolveSize - (this.A01 * 2)) / 3;
            int i15 = this.A05;
            int iMin2 = Math.min(i14, i15);
            if (iMin2 < i15) {
                this.A05 = iMin2;
                this.A0I = A04();
                while (i5 < this.A00) {
                    A02(fbUserSessionA02, i5);
                }
                if (iA03 != 2) {
                }
            }
            if (iA03 == 4) {
            }
            this.A07 = View.resolveSize(i3 + i4, i);
        } else {
            if (iA03 == 1) {
                Point pointA00 = A00(iResolveSize, iResolveSize2);
                int iMakeMeasureSpec5 = View.MeasureSpec.makeMeasureSpec(pointA00.x, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
                int iMakeMeasureSpec6 = View.MeasureSpec.makeMeasureSpec(pointA00.y, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
                int i16 = pointA00.x;
                int i17 = pointA00.y;
                this.A07 = View.resolveSize(i16, i);
                this.A06 = View.resolveSize(i17, i2);
                Point[] pointArr = this.A0I;
                if (pointArr != null) {
                    int i18 = this.A07;
                    Point point = pointArr[0];
                    C24750yX.A0F(point);
                    if (i18 != point.x || this.A06 != ECK.A0D(this, 0).y) {
                        this.A0I = A04();
                    }
                    View childAt3 = getChildAt(0);
                    C24750yX.A0C(childAt3);
                    measureChild(childAt3, iMakeMeasureSpec5, iMakeMeasureSpec6);
                }
            }
            if (iA03 != 2) {
            }
        }
        setMeasuredDimension(Math.min(this.A07, iResolveSize), Math.min(this.A06, iResolveSize2));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ThreadViewImageAttachmentView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ ThreadViewImageAttachmentView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ThreadViewImageAttachmentView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }
}
