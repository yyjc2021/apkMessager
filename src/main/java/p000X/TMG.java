package p000X;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TMG {
    public static final C59888TzL A05 = new C59888TzL();
    public final C59752Twn A03;
    public final ArrayList A04;
    public final Rect A01 = AbstractC36435HSq.A0Y();
    public final Rect A00 = AbstractC36435HSq.A0Y();
    public final Rect A02 = AbstractC36435HSq.A0Y();

    public TMG() {
        U6C u6c = new U6C() { // from class: X.Tbh
        };
        C59752Twn c59752Twn = new C59752Twn();
        c59752Twn.A05 = u6c;
        long[] jArr = AbstractC42111su.A00;
        c59752Twn.A03 = new C42121sv(6);
        C2JQ c2jq = C2JP.A00;
        c59752Twn.A04 = new C2JQ(6);
        c59752Twn.A02 = new C42121sv(6);
        C56375S3u c56375S3u = AbstractC57734SuI.A00;
        c59752Twn.A01 = new C56375S3u(6);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = c59752Twn;
        this.A04 = AnonymousClass001.A0t();
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x00e1 A[Catch: all -> 0x020b, TryCatch #0 {all -> 0x020b, blocks: (B:36:0x006f, B:38:0x007f, B:45:0x009d, B:46:0x00a7, B:47:0x00a8, B:57:0x00d0, B:58:0x00d7, B:59:0x00da, B:61:0x00e1, B:63:0x00ed, B:65:0x00f3, B:67:0x010d, B:68:0x010f, B:70:0x0115, B:73:0x011c, B:55:0x00c5, B:56:0x00cc, B:53:0x00b7, B:54:0x00be, B:106:0x01a7, B:109:0x01c6, B:111:0x01cc, B:118:0x01dd, B:120:0x01e5, B:115:0x01d3, B:117:0x01db, B:122:0x01ee, B:123:0x0206, B:74:0x011f, B:76:0x012a, B:77:0x0136, B:79:0x013c, B:83:0x014d, B:85:0x0153, B:87:0x015b, B:90:0x0169, B:92:0x016f, B:94:0x017f, B:98:0x018a, B:102:0x0196, B:105:0x01a4), top: B:130:0x006f, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View A00(ViewGroup viewGroup, View view, int i) {
        int i2;
        View viewA00;
        int iWidth;
        int size;
        int iHeight;
        if (view != viewGroup) {
            ViewGroup viewGroup2 = null;
            Object parent = view.getParent();
            while (true) {
                if (!(parent instanceof ViewGroup)) {
                    break;
                }
                if (parent != viewGroup) {
                    if (((ViewGroup) parent).getTouchscreenBlocksFocus() && view.getContext().getPackageManager().hasSystemFeature("android.hardware.touchscreen")) {
                        viewGroup2 = (ViewGroup) parent;
                    }
                    parent = ((View) parent).getParent();
                } else if (viewGroup2 != null) {
                    viewGroup = viewGroup2;
                }
            }
        }
        View viewA002 = AbstractC41001JaY.A00(view, viewGroup, i);
        View viewA003 = viewA002;
        boolean z = true;
        while (viewA002 != null) {
            if (viewA002.isFocusable() && viewA002.getVisibility() == 0 && (!viewA002.isInTouchMode() || viewA002.isFocusableInTouchMode())) {
                break;
            }
            viewA002 = AbstractC41001JaY.A00(viewA002, viewGroup, i);
            boolean z2 = !z;
            if (!z) {
                viewA003 = viewA003 != null ? AbstractC41001JaY.A00(viewA003, viewGroup, i) : null;
                if (viewA003 == viewA002) {
                    break;
                }
            }
            z = z2;
        }
        viewA002 = null;
        if (viewA002 != null) {
            return viewA002;
        }
        ArrayList<View> arrayList = this.A04;
        try {
            arrayList.clear();
            viewGroup.addFocusables(arrayList, i, viewGroup.isInTouchMode() ? 1 : 0);
            if (!arrayList.isEmpty()) {
                Rect rect = this.A01;
                view.getFocusedRect(rect);
                viewGroup.offsetDescendantRectToMyCoords(view, rect);
                if (i == 1 || i == 2) {
                    try {
                        C59752Twn c59752Twn = this.A03;
                        c59752Twn.A00 = viewGroup;
                        int size2 = arrayList.size();
                        for (int i3 = 0; i3 < size2; i3++) {
                            c59752Twn.A01.A08(arrayList.get(i3), i3);
                        }
                        int iA06 = ECF.A06(arrayList);
                        if (iA06 >= 0) {
                            while (true) {
                                int i4 = iA06 - 1;
                                View view2 = arrayList.get(iA06);
                                int nextFocusForwardId = view2.getNextFocusForwardId();
                                if (nextFocusForwardId != 0 && nextFocusForwardId != -1 && (viewA00 = AbstractC41001JaY.A00(view2, viewGroup, 2)) != null && c59752Twn.A01.A04(viewA00) >= 0) {
                                    c59752Twn.A03.A0E(view2, viewA00);
                                    c59752Twn.A04.A0C(viewA00);
                                }
                                if (i4 < 0) {
                                    break;
                                }
                                iA06 = i4;
                            }
                        }
                        int iA062 = ECF.A06(arrayList);
                        if (iA062 >= 0) {
                            while (true) {
                                int i5 = iA062 - 1;
                                View viewA04 = arrayList.get(iA062);
                                if (c59752Twn.A03.A04(viewA04) != null && !c59752Twn.A04.A05(viewA04)) {
                                    Object obj = viewA04;
                                    while (viewA04 != null) {
                                        C42121sv c42121sv = c59752Twn.A02;
                                        Object objA04 = c42121sv.A04(viewA04);
                                        if (objA04 != null) {
                                            if (objA04 == obj) {
                                                break;
                                            }
                                            viewA04 = obj;
                                            obj = objA04;
                                        }
                                        c42121sv.A0E(viewA04, obj);
                                        viewA04 = c59752Twn.A03.A04(viewA04);
                                    }
                                }
                                if (i5 < 0) {
                                    break;
                                }
                                iA062 = i5;
                            }
                        }
                        Collections.sort(arrayList, c59752Twn);
                        c59752Twn.A00 = null;
                        c59752Twn.A02.A0B();
                        c59752Twn.A04.A06();
                        c59752Twn.A01.A07();
                        c59752Twn.A03.A0B();
                        int size3 = arrayList.size();
                        viewA002 = null;
                        if (size3 >= 2) {
                            if (i != 1) {
                                int iLastIndexOf = arrayList.lastIndexOf(view);
                                if (iLastIndexOf < 0 || (i2 = iLastIndexOf + 1) >= size3) {
                                    i2 = 0;
                                }
                            } else {
                                int iIndexOf = arrayList.indexOf(view);
                                i2 = size3 - 1;
                                if (iIndexOf > 0) {
                                    i2 = iIndexOf - 1;
                                }
                            }
                            viewA002 = arrayList.get(i2);
                            if (viewA002 == null) {
                                viewA002 = arrayList.get(size3 - 1);
                            }
                        }
                    } catch (Throwable th) {
                        C59752Twn c59752Twn2 = this.A03;
                        c59752Twn2.A00 = null;
                        c59752Twn2.A02.A0B();
                        c59752Twn2.A04.A06();
                        c59752Twn2.A01.A07();
                        c59752Twn2.A03.A0B();
                        throw th;
                    }
                } else {
                    if (i != 17 && i != 33 && i != 66 && i != 130) {
                        throw AbstractC10760Rg.A03(AbstractC22351AkC.A00(422), i);
                    }
                    Rect rect2 = this.A00;
                    rect2.set(rect);
                    if (i != 17) {
                        if (i == 33) {
                            iHeight = rect.height() + 1;
                        } else if (i != 66) {
                            if (i == 130) {
                                iHeight = (-rect.height()) - 1;
                            }
                            size = arrayList.size();
                            viewA002 = null;
                            for (int i6 = 0; i6 < size; i6++) {
                                View view3 = arrayList.get(i6);
                                if (!C24750yX.areEqual(view3, view) && !C24750yX.areEqual(view3, viewGroup)) {
                                    Rect rect3 = this.A02;
                                    view3.getFocusedRect(rect3);
                                    viewGroup.offsetDescendantRectToMyCoords(view3, rect3);
                                    TNO tnoA00 = AbstractC57397Smb.A00(rect3);
                                    TNO tnoA002 = AbstractC57397Smb.A00(rect2);
                                    TNO tnoA003 = AbstractC57397Smb.A00(rect);
                                    TGF tgfA00 = AbstractC57388SmS.A00(i);
                                    if (TVy.A09(tnoA00, tnoA002, tnoA003, tgfA00 != null ? tgfA00.A00 : 1)) {
                                        rect2.set(rect3);
                                        viewA002 = view3;
                                    }
                                }
                            }
                        } else {
                            iWidth = (-rect.width()) - 1;
                        }
                        rect2.offset(0, iHeight);
                        size = arrayList.size();
                        viewA002 = null;
                        while (i6 < size) {
                        }
                    } else {
                        iWidth = rect.width() + 1;
                    }
                    rect2.offset(iWidth, 0);
                    size = arrayList.size();
                    viewA002 = null;
                    while (i6 < size) {
                    }
                }
            }
            return viewA002;
        } finally {
            arrayList.clear();
        }
    }
}
