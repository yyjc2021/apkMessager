package p000X;

import android.graphics.Rect;
import android.hardware.Camera;
import android.text.TextUtils;
import android.util.Log;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Qlc */
/* loaded from: classes10.dex */
public abstract class AbstractC54004Qlc {
    public static final Rect A00 = new Rect(-1000, -1000, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);

    /* JADX WARN: Removed duplicated region for block: B:35:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList A00(Rect rect) {
        int i;
        int i2;
        int i3;
        Rect rect2 = A00;
        if (!rect.intersect(rect2) && !rect2.contains(rect)) {
            int i4 = rect.right;
            int i5 = rect2.left;
            int i6 = 0;
            if (i4 <= i5) {
                i4 = rect.left;
            } else {
                int i7 = rect.left;
                i5 = rect2.right;
                if (i7 < i5) {
                    i = 0;
                }
                i2 = rect.bottom;
                i3 = rect2.top;
                if (i2 > i3) {
                    i2 = rect.top;
                } else {
                    int i8 = rect.top;
                    i3 = rect2.bottom;
                    if (i8 >= i3) {
                    }
                    rect.offset(i, i6);
                    rect.intersect(rect2);
                }
                i6 = i3 - i2;
                rect.offset(i, i6);
                rect.intersect(rect2);
            }
            i = i5 - i4;
            i2 = rect.bottom;
            i3 = rect2.top;
            if (i2 > i3) {
            }
            i6 = i3 - i2;
            rect.offset(i, i6);
            rect.intersect(rect2);
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new Camera.Area(rect, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE));
        return arrayListA0t;
    }

    public static ArrayList A01(String str) {
        if (TextUtils.isEmpty(str)) {
            return AnonymousClass001.A0t();
        }
        TextUtils.SimpleStringSplitter simpleStringSplitter = new TextUtils.SimpleStringSplitter(',');
        simpleStringSplitter.setString(str);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator<String> it = simpleStringSplitter.iterator();
        while (it.hasNext()) {
            AbstractC93734aB.A1a(arrayListA0t, it);
        }
        return arrayListA0t;
    }

    public static ArrayList A02(String str) {
        if (str == null || str.isEmpty() || str.charAt(0) != '(' || str.charAt(str.length() - 1) != ')') {
            AbstractC50863Ofy.A1R("Invalid area string=", str, "ParametersHelper");
        } else if (!str.equals("(0,0,0,0,0)") && !str.equals("(0, 0, 0, 0, 0)")) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            int iIndexOf = 0;
            do {
                int iIndexOf2 = str.indexOf(41, iIndexOf);
                String strSubstring = str.substring(iIndexOf, iIndexOf2 + 1);
                Camera.Area area = null;
                if (strSubstring == null || strSubstring.isEmpty() || strSubstring.charAt(0) != '(' || strSubstring.charAt(AbstractC44810L6p.A03(strSubstring, 1)) != ')') {
                    AbstractC50863Ofy.A1R("Invalid area string=", strSubstring, "ParametersHelper");
                } else {
                    Rect rectA0Y = AbstractC36435HSq.A0Y();
                    try {
                        int iIndexOf3 = strSubstring.indexOf(44);
                        rectA0Y.left = AbstractC50864Ofz.A0C(strSubstring, 1, iIndexOf3);
                        int i = iIndexOf3 + 1;
                        int iIndexOf4 = strSubstring.indexOf(44, i);
                        rectA0Y.top = AbstractC50864Ofz.A0C(strSubstring, i, iIndexOf4);
                        int i2 = iIndexOf4 + 1;
                        int iIndexOf5 = strSubstring.indexOf(44, i2);
                        rectA0Y.right = AbstractC50864Ofz.A0C(strSubstring, i2, iIndexOf5);
                        int i3 = iIndexOf5 + 1;
                        int iIndexOf6 = strSubstring.indexOf(44, i3);
                        rectA0Y.bottom = AbstractC50864Ofz.A0C(strSubstring, i3, iIndexOf6);
                        int i4 = iIndexOf6 + 1;
                        int iIndexOf7 = strSubstring.indexOf(44, i4);
                        if (iIndexOf7 == -1) {
                            iIndexOf7 = strSubstring.indexOf(41, i4);
                        }
                        area = new Camera.Area(rectA0Y, AbstractC50864Ofz.A0C(strSubstring, i4, iIndexOf7));
                    } catch (NumberFormatException | StringIndexOutOfBoundsException e) {
                        Log.e("ParametersHelper", AbstractC10760Rg.A0Z("Invalid area string=", strSubstring), e);
                    }
                }
                if (area != null) {
                    arrayListA0t.add(area);
                }
                iIndexOf = str.indexOf(40, iIndexOf2);
            } while (iIndexOf != -1);
            if (!arrayListA0t.isEmpty()) {
                if (arrayListA0t.size() == 1) {
                    Camera.Area area2 = (Camera.Area) arrayListA0t.get(0);
                    Rect rect = area2.rect;
                    C06D.A02(rect);
                    if (rect.left == 0 && rect.top == 0 && rect.right == 0 && rect.bottom == 0 && area2.weight == 0) {
                        return null;
                    }
                }
                return arrayListA0t;
            }
        }
        return null;
    }

    public static List A03(List list) {
        if (list == null) {
            return Collections.emptyList();
        }
        int size = list.size();
        ArrayList arrayListA0u = AnonymousClass001.A0u(size);
        for (int i = 0; i < size; i++) {
            arrayListA0u.add(new C53992Qki((Camera.Size) list.get(i)));
        }
        return Collections.unmodifiableList(arrayListA0u);
    }
}
