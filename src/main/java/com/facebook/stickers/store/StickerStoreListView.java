package com.facebook.stickers.store;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewManager;
import android.view.WindowManager;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.widget.listview.BetterListView;
import com.google.common.base.Preconditions;
import p000X.AbstractC11090Sv;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36439HSu;
import p000X.AbstractC36440HSv;
import p000X.AbstractC43441vY;
import p000X.AnonymousClass001;
import p000X.AnonymousClass039;
import p000X.C0DX;
import p000X.C0Js;
import p000X.C0NH;
import p000X.C18O;
import p000X.C272118f;
import p000X.C28231Dh;
import p000X.C47850MpL;
import p000X.InterfaceC44135Krf;
import p000X.JTT;
import p000X.LJK;
import p000X.M2P;

/* loaded from: classes8.dex */
public class StickerStoreListView extends BetterListView {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public int A0A;
    public int A0B;
    public int A0C;
    public int A0D;
    public int A0E;
    public int A0F;
    public int A0G;
    public long A0H;
    public Bitmap A0I;
    public Drawable A0J;
    public Drawable A0K;
    public WindowManager.LayoutParams A0L;
    public WindowManager A0M;
    public ImageView A0N;
    public LinearLayout A0O;
    public C0Js A0P;
    public JTT A0Q;
    public C47850MpL A0R;
    public final int A0S;
    public final Rect A0T;
    public final C0NH A0U;

    public StickerStoreListView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A0T = AbstractC36435HSq.A0Y();
        this.A01 = -1;
        this.A00 = -1;
        this.A09 = -1;
        this.A0G = -1;
        this.A0K = null;
        this.A0J = null;
        this.A0U = C18O.A0D();
        this.A0S = AbstractC36437HSs.A08(context);
        this.A0Q = new JTT(this);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, AbstractC43441vY.A0Z, 0, 0);
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, 0);
            this.A01 = dimensionPixelSize;
            this.A00 = (dimensionPixelSize * 2) - 1;
            this.A09 = typedArrayObtainStyledAttributes.getResourceId(2, -1);
            this.A0G = typedArrayObtainStyledAttributes.getResourceId(4, -1);
            this.A0K = typedArrayObtainStyledAttributes.getDrawable(1);
            this.A0J = typedArrayObtainStyledAttributes.getDrawable(0);
            Resources resources = getResources();
            this.A07 = AbstractC36435HSq.A0J(resources, 2132344938);
            this.A0C = AbstractC36435HSq.A0J(resources, C01882._name_removed__res_0x7f190008);
            typedArrayObtainStyledAttributes.recycle();
        }
        Preconditions.checkArgument(C18O.A1T(this.A01), "Item height must be > 0");
        Preconditions.checkArgument(this.A09 > 0, "Grabber id must be valid");
        this.A0P = (C0Js) C272118f.A01(65750);
        this.A0D = -1;
        this.A02 = -1;
        this.A0E = -1;
        this.A03 = -1;
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A2J, 0, 0);
        this.A0D = typedArrayObtainStyledAttributes2.getResourceId(2, -1);
        this.A02 = typedArrayObtainStyledAttributes2.getResourceId(0, -1);
        this.A0E = typedArrayObtainStyledAttributes2.getResourceId(3, -1);
        this.A03 = typedArrayObtainStyledAttributes2.getResourceId(1, -1);
        typedArrayObtainStyledAttributes2.recycle();
    }

    private void A00() {
        if (this.A0O != null) {
            ((ViewManager) C28231Dh.A01(getContext(), 131208)).removeView(this.A0O);
            ImageView imageView = this.A0N;
            Preconditions.checkNotNull(imageView);
            imageView.setImageDrawable(null);
            this.A0N = null;
            this.A0O = null;
        }
        Bitmap bitmap = this.A0I;
        if (bitmap != null) {
            bitmap.recycle();
            this.A0I = null;
        }
    }

    public static void A02(View view, int i, int i2) {
        View viewFindViewById;
        if (i == -1 || (viewFindViewById = view.findViewById(i)) == null) {
            return;
        }
        viewFindViewById.setVisibility(i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x00a7 A[PHI: r2
      0x00a7: PHI (r2v2 int) = (r2v1 int), (r2v4 int) binds: [B:78:0x009d, B:80:0x00a5] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A03(StickerStoreListView stickerStoreListView) {
        int i;
        int i2;
        if (stickerStoreListView.A0P.now() - stickerStoreListView.A0H >= 25) {
            Preconditions.checkNotNull(stickerStoreListView.getAdapter());
            int count = ((ArrayAdapter) ((InterfaceC44135Krf) stickerStoreListView.getAdapter())).getCount() - 1;
            Preconditions.checkNotNull(stickerStoreListView.getAdapter());
            int i3 = 0;
            int count2 = ((ArrayAdapter) ((InterfaceC44135Krf) stickerStoreListView.getAdapter())).getCount() - 1;
            int i4 = stickerStoreListView.A06;
            if (i4 > count2) {
                i3 = count2;
            } else if (i4 >= 0) {
                i3 = i4;
            }
            int firstVisiblePosition = i3 - stickerStoreListView.getFirstVisiblePosition();
            int i5 = stickerStoreListView.A06;
            if (i5 >= stickerStoreListView.A08 && i5 < count) {
                firstVisiblePosition++;
            }
            int lastVisiblePosition = (stickerStoreListView.getLastVisiblePosition() - stickerStoreListView.getFirstVisiblePosition()) + 1;
            int firstVisiblePosition2 = stickerStoreListView.A08 - stickerStoreListView.getFirstVisiblePosition();
            int i6 = stickerStoreListView.A08;
            if (i6 == count && stickerStoreListView.A06 >= count) {
                firstVisiblePosition--;
            } else if (i6 == 0 && stickerStoreListView.A06 < 0) {
                firstVisiblePosition++;
            }
            if (0 == count) {
                stickerStoreListView.A05(stickerStoreListView.getChildAt(firstVisiblePosition2), stickerStoreListView.A01, 80, 4);
                return;
            }
            for (int i7 = 0; i7 < lastVisiblePosition; i7++) {
                View childAt = stickerStoreListView.getChildAt(i7);
                if (childAt == null) {
                    break;
                }
                int i8 = stickerStoreListView.A01;
                if (i7 == firstVisiblePosition2) {
                    i8 = 1;
                    i = 80;
                    i2 = 4;
                } else if (i7 == firstVisiblePosition) {
                    i8 = stickerStoreListView.A00;
                    i = stickerStoreListView.A06 < count ? 80 : 48;
                    i2 = 0;
                }
                stickerStoreListView.A05(childAt, i8, i, i2);
            }
            stickerStoreListView.layoutChildren();
        }
    }

    private void A05(View view, int i, int i2, int i3) {
        M2P m2p;
        ImageView imageView;
        if ((view instanceof M2P) && (imageView = (m2p = (M2P) view).A05) != null && imageView.getVisibility() == 0) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = -2;
            view.setVisibility(i3);
            if (i == this.A00) {
                int i4 = this.A0E;
                if (i2 == 48) {
                    A02(view, i4, 8);
                    A02(view, this.A03, 0);
                    A02(view, this.A0D, 8);
                } else {
                    A02(view, i4, 0);
                    A02(view, this.A03, 8);
                    A02(view, this.A0D, 0);
                }
                A02(view, this.A02, 0);
            } else {
                A02(view, this.A0E, 8);
                A02(view, this.A03, 8);
                A02(view, this.A0D, 8);
                A02(view, this.A02, 0);
                if (i != this.A01) {
                    layoutParams.height = i;
                }
            }
            if (i3 != 0) {
                m2p.A0I = false;
            }
            view.setLayoutParams(layoutParams);
        }
    }

    @Override // android.widget.ListView
    public final void addFooterView(View view, Object obj, boolean z) {
        throw AnonymousClass001.A0T("Footers are not supported with DragSortListView in conjunction with remove_mode");
    }

    @Override // com.facebook.widget.listview.BetterListView, android.widget.ListView
    public final void addHeaderView(View view, Object obj, boolean z) {
        throw AnonymousClass001.A0T("Headers are not supported with DragSortListView");
    }

    @Override // com.facebook.widget.listview.BetterListView, android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-1994134068);
        super.onDetachedFromWindow();
        A00();
        C0DX.A0C(-308498470, iA06);
    }

    @Override // com.facebook.widget.listview.BetterListView, android.widget.AbsListView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int iA0K;
        int iA0L;
        int iPointToPosition;
        ImageView imageView;
        int visibility;
        if (this.A0R != null && motionEvent.getAction() == 0 && (iPointToPosition = pointToPosition((iA0K = AbstractC36435HSq.A0K(motionEvent)), (iA0L = AbstractC36435HSq.A0L(motionEvent)))) != -1) {
            View viewA0F = AbstractC36440HSv.A0F(this, iPointToPosition);
            if ((viewA0F instanceof M2P) && (imageView = ((M2P) viewA0F).A05) != null && imageView.getVisibility() == 0) {
                this.A05 = AbstractC36435HSq.A0N(viewA0F, iA0L);
                this.A04 = ((int) motionEvent.getRawY()) - iA0L;
                View viewFindViewById = viewA0F.findViewById(this.A09);
                Rect rect = this.A0T;
                Preconditions.checkNotNull(viewFindViewById);
                rect.left = viewFindViewById.getLeft();
                rect.right = viewFindViewById.getRight();
                rect.top = viewFindViewById.getTop();
                rect.bottom = viewFindViewById.getBottom();
                if (rect.left > iA0K || iA0K > rect.right) {
                    this.A0O = null;
                } else {
                    View viewFindViewById2 = viewA0F.findViewById(this.A0G);
                    if (viewFindViewById2 != null) {
                        visibility = viewFindViewById2.getVisibility();
                        if (visibility == 0) {
                            viewFindViewById2.setVisibility(4);
                        }
                    } else {
                        visibility = 4;
                    }
                    boolean zIsDrawingCacheEnabled = viewA0F.isDrawingCacheEnabled();
                    boolean zWillNotCacheDrawing = viewA0F.willNotCacheDrawing();
                    viewA0F.setDrawingCacheEnabled(true);
                    viewA0F.setWillNotCacheDrawing(false);
                    try {
                        if (viewA0F.getDrawingCache() != null) {
                            Bitmap drawingCache = viewA0F.getDrawingCache();
                            Preconditions.checkNotNull(drawingCache);
                            AbstractC11090Sv.A00(drawingCache);
                            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawingCache);
                            if (visibility == 0) {
                                Preconditions.checkNotNull(viewFindViewById2);
                                viewFindViewById2.setVisibility(0);
                            }
                            Rect rectA0Y = AbstractC36435HSq.A0Y();
                            getGlobalVisibleRect(rectA0Y, null);
                            int i = rectA0Y.left;
                            A00();
                            this.A0H = this.A0P.now();
                            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                            this.A0L = layoutParams;
                            layoutParams.gravity = 51;
                            layoutParams.x = i;
                            layoutParams.y = (iA0L - this.A05) + this.A04;
                            Context context = getContext();
                            if (AnonymousClass039.A00(context, Activity.class) == null) {
                                this.A0L.type = 2038;
                            }
                            WindowManager.LayoutParams layoutParams2 = this.A0L;
                            ((ViewGroup.LayoutParams) layoutParams2).height = -2;
                            ((ViewGroup.LayoutParams) layoutParams2).width = -2;
                            layoutParams2.flags = 408;
                            layoutParams2.format = -3;
                            layoutParams2.windowAnimations = 0;
                            ImageView imageView2 = new ImageView(context);
                            this.A0N = imageView2;
                            Drawable drawable = this.A0K;
                            if (drawable != null) {
                                imageView2.setBackgroundDrawable(drawable);
                            }
                            this.A0N.setImageBitmap(bitmapCreateBitmap);
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.addView(this.A0N);
                            Drawable drawable2 = this.A0J;
                            if (drawable2 != null) {
                                linearLayout.setBackgroundDrawable(drawable2);
                            }
                            this.A0I = bitmapCreateBitmap;
                            WindowManager windowManager = (WindowManager) C28231Dh.A01(context, 131208);
                            this.A0M = windowManager;
                            windowManager.addView(linearLayout, this.A0L);
                            this.A0O = linearLayout;
                            this.A06 = iPointToPosition;
                            this.A08 = iPointToPosition;
                            int height = getHeight();
                            this.A0A = height;
                            int i2 = this.A0S;
                            this.A0F = Math.min(iA0L - i2, height / 3);
                            this.A0B = Math.max(iA0L + i2, (height * 2) / 3);
                            return false;
                        }
                        this.A0U.DBI("bookmark", AnonymousClass001.A0Z(viewA0F, "The drawing cache is null while dragging the item in the list! ", AnonymousClass001.A0k()));
                    } finally {
                        viewA0F.setDrawingCacheEnabled(zIsDrawingCacheEnabled);
                        viewA0F.setWillNotCacheDrawing(zWillNotCacheDrawing);
                    }
                }
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x01ad  */
    @Override // com.facebook.widget.listview.BetterListView, android.widget.AbsListView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        int i;
        int i2;
        int i3;
        M2P m2p;
        ImageView imageView;
        int iA05 = C0DX.A05(1362634760);
        if (this.A0R == null || this.A0O == null) {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
            i = 657585651;
        } else {
            int action = motionEvent.getAction();
            AbstractC36439HSu.A1A(this);
            zOnTouchEvent = true;
            if (action == 0) {
                motionEvent.getX();
                int iA0L = AbstractC36435HSq.A0L(motionEvent);
                LinearLayout linearLayout = this.A0O;
                WindowManager.LayoutParams layoutParams = this.A0L;
                layoutParams.y = (iA0L - this.A05) + this.A04;
                this.A0M.updateViewLayout(linearLayout, layoutParams);
                int i4 = (iA0L - this.A05) - (this.A01 / 2);
                int i5 = 0;
                Rect rect = this.A0T;
                int childCount = getChildCount();
                while (true) {
                    childCount--;
                    if (childCount < 0) {
                        break;
                    }
                    getChildAt(childCount).getHitRect(rect);
                    if (rect.contains(0, i4)) {
                        int firstVisiblePosition = getFirstVisiblePosition() + childCount;
                        if (firstVisiblePosition >= 0) {
                            i5 = firstVisiblePosition;
                            if (firstVisiblePosition > this.A08 || (i5 = firstVisiblePosition + 1) >= 0) {
                            }
                        }
                    }
                }
                if (i4 < 0) {
                    this.A06 = i5;
                    A03(this);
                    int i6 = this.A0A;
                    int i7 = i6 / 3;
                    if (iA0L >= i7) {
                        this.A0F = i7;
                    }
                    int i8 = (i6 * 2) / 3;
                    if (iA0L <= i8) {
                        this.A0B = i8;
                    }
                    JTT jtt = this.A0Q;
                    StickerStoreListView stickerStoreListView = jtt.A04;
                    if (iA0L > stickerStoreListView.A0B) {
                        int lastVisiblePosition = stickerStoreListView.getLastVisiblePosition();
                        Preconditions.checkNotNull((InterfaceC44135Krf) stickerStoreListView.getAdapter());
                        if (lastVisiblePosition < (((ArrayAdapter) r0).getCount() - 1) + 2) {
                            int i9 = stickerStoreListView.A0A;
                            int i10 = (stickerStoreListView.A0B + i9) / 2;
                            if (iA0L > i10) {
                                float f = (iA0L - i10) / (i9 - i10);
                                i2 = (int) (stickerStoreListView.A0C + ((stickerStoreListView.A07 - r2) * f));
                            } else {
                                i2 = stickerStoreListView.A0C;
                            }
                        } else if (iA0L < stickerStoreListView.A0F) {
                            int firstVisiblePosition2 = stickerStoreListView.getFirstVisiblePosition();
                            Preconditions.checkNotNull(stickerStoreListView.getAdapter());
                            if (firstVisiblePosition2 > -2) {
                                int i11 = stickerStoreListView.A0F / 2;
                                if (iA0L < i11) {
                                    float f2 = (i11 - iA0L) / i11;
                                    i3 = (int) (stickerStoreListView.A0C + ((stickerStoreListView.A07 - r2) * f2));
                                } else {
                                    i3 = stickerStoreListView.A0C;
                                }
                                i2 = -i3;
                            } else {
                                i2 = 0;
                            }
                        }
                        float f3 = i2;
                        jtt.A00 = f3;
                        if (!jtt.A02 && f3 != 0.0f) {
                            jtt.A02 = true;
                            jtt.A01 = stickerStoreListView.A0P.now();
                            stickerStoreListView.postOnAnimation(jtt.A03);
                        }
                    }
                }
                i = 159570313;
            } else if (action == 1) {
                this.A0O.getDrawingRect(this.A0T);
                this.A0Q.A00 = 0.0f;
                int i12 = 0;
                while (true) {
                    if (getChildAt(i12) == null) {
                        layoutChildren();
                        if (getChildAt(i12) == null) {
                            break;
                        }
                    }
                    i12++;
                }
                for (int i13 = 0; i13 < getChildCount(); i13++) {
                    View childAt = getChildAt(i13);
                    if ((childAt instanceof M2P) && (imageView = (m2p = (M2P) childAt).A05) != null && imageView.getVisibility() == 0) {
                        A02(childAt, this.A0D, 8);
                        A02(childAt, this.A02, 0);
                        A02(childAt, this.A0E, 8);
                        A02(childAt, this.A03, 8);
                        m2p.A0I = true;
                        ViewGroup.LayoutParams layoutParams2 = childAt.getLayoutParams();
                        layoutParams2.height = this.A01;
                        childAt.setLayoutParams(layoutParams2);
                        childAt.setVisibility(0);
                    }
                }
                A00();
                C47850MpL c47850MpL = this.A0R;
                if (c47850MpL != null) {
                    int i14 = this.A06;
                    int i15 = this.A08;
                    if (i14 != i15) {
                        Preconditions.checkNotNull(getAdapter());
                        int i16 = 0;
                        int count = ((ArrayAdapter) ((InterfaceC44135Krf) getAdapter())).getCount() - 1;
                        int i17 = this.A06;
                        if (i17 > count) {
                            i16 = count;
                        } else if (i17 >= 0) {
                            i16 = i17;
                        }
                        LJK ljk = c47850MpL.A00.A09;
                        Object item = ljk.getItem(i15);
                        ljk.remove(item);
                        ljk.insert(item, i16);
                        ljk.A07 = true;
                    }
                }
                i = 159570313;
            } else {
                if (action != 2) {
                    if (action == 3) {
                    }
                }
                i = 159570313;
            }
        }
        C0DX.A0B(i, iA05);
        return zOnTouchEvent;
    }

    @Override // com.facebook.widget.listview.BetterListView, android.widget.ListView, android.widget.AbsListView
    public final void setAdapter(ListAdapter listAdapter) {
        if (listAdapter != null && !(listAdapter instanceof InterfaceC44135Krf)) {
            throw AnonymousClass001.A0T("DragSortListView expects a DragSortListAdapter based adapter");
        }
        super.setAdapter(listAdapter);
    }

    public StickerStoreListView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.widget.ListView
    public final void addFooterView(View view) {
        throw AnonymousClass001.A0T("Footers are not supported with DragSortListView in conjunction with remove_mode");
    }

    @Override // com.facebook.widget.listview.BetterListView, android.widget.ListView
    public final void addHeaderView(View view) {
        throw AnonymousClass001.A0T("Headers are not supported with DragSortListView");
    }
}
