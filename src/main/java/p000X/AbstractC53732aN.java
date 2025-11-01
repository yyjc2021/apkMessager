package p000X;

import android.view.View;
import com.facebook.media.attachment.Kaleidoscope;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;

/* renamed from: X.2aN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC53732aN {
    public static final int A00(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int i2 = Integer.MIN_VALUE;
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                return View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 0);
            }
            i2 = Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING;
            if (mode != 1073741824) {
                throw AnonymousClass001.A0P("Unexpected size spec mode");
            }
        }
        return View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), i2);
    }

    public static final int A01(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        if (mode == Integer.MIN_VALUE) {
            return Math.min(View.MeasureSpec.getSize(i), i2);
        }
        if (mode == 0) {
            return i2;
        }
        if (mode == 1073741824) {
            return View.MeasureSpec.getSize(i);
        }
        throw AnonymousClass001.A0P("Unexpected size spec mode");
    }

    public static final C03R A02(int i, int i2, int i3) {
        int iA02;
        int iValueOf;
        Integer numValueOf;
        if (i == i2) {
            iValueOf = Integer.valueOf(AbstractC066207a.A02(-1, i, i2));
            iA02 = AbstractC066207a.A02(-1, i, i2);
        } else {
            iA02 = Integer.MAX_VALUE;
            if (i2 != Integer.MAX_VALUE) {
                if (i3 != Integer.MIN_VALUE) {
                    Integer numValueOf2 = Integer.valueOf(i2);
                    return new C03R(numValueOf2, numValueOf2);
                }
                iValueOf = 0;
                numValueOf = Integer.valueOf(i2);
                return new C03R(iValueOf, numValueOf);
            }
            iValueOf = 0;
        }
        numValueOf = Integer.valueOf(iA02);
        return new C03R(iValueOf, numValueOf);
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x00ff, code lost:
    
        if (r8 > r3) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x010e, code lost:
    
        if (r8 > r3) goto L49;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v18, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v20, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A03(C44301x5 c44301x5, float f, int i, int i2) {
        boolean z;
        String str;
        C24750yX.A0G(c44301x5, 3);
        if (Float.isNaN(f) || Float.isInfinite(f) || f == 0.0f) {
            z = true;
        } else {
            z = false;
            if (f <= 0.0f) {
                throw AnonymousClass001.A0L("The aspect ratio must be a positive number");
            }
        }
        if (AnonymousClass050.enableLoggingForInvalidAspectRatio && z) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            C24750yX.A0C(stackTrace);
            for (StackTraceElement stackTraceElement : stackTrace) {
                sbA0k.append(AbstractC10760Rg.A0M(stackTraceElement.toString(), '\n'));
            }
            String string = sbA0k.toString();
            C1HA c1ha = C1HA.A02;
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (c1ha.compareTo(C1H9.A00()) >= 0) {
                Set set = C1H9.A00;
                if (!set.isEmpty()) {
                    Iterator it = set.iterator();
                    ?? A0q = 0;
                    while (true) {
                        str = "Litho.DebugInfo";
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        String[] strArr = ((AnonymousClass493) next).A00;
                        if (AbstractC061004r.A0I("Litho.DebugInfo", strArr) || AbstractC061004r.A0I("*", strArr)) {
                            A0q = C18O.A0q(A0q);
                            A0q.add(next);
                        }
                    }
                    if (A0q == 0) {
                        A0q = C17700kr.A00;
                    }
                    if (!A0q.isEmpty()) {
                        LinkedHashMap linkedHashMapA10 = C18N.A10();
                        linkedHashMapA10.put("name", "INVALID_ASPECT_RATIO");
                        linkedHashMapA10.put("aspectRatio", Float.valueOf(f));
                        linkedHashMapA10.put(Property.SYMBOL_Z_ORDER_SOURCE, string);
                        C81993rC c81993rC = new C81993rC(c1ha, str, "-1", linkedHashMapA10, jCurrentTimeMillis);
                        Iterator it2 = A0q.iterator();
                        while (it2.hasNext()) {
                            C18O.A1J(c81993rC, it2);
                        }
                    }
                }
            }
        }
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        int iCeil = (int) Math.ceil(size / f);
        int iCeil2 = (int) Math.ceil(size2 * f);
        if (mode == 0 && mode2 == 0) {
            c44301x5.A01 = 0;
            c44301x5.A00 = 0;
            return;
        }
        if (mode != Integer.MIN_VALUE || mode2 != Integer.MIN_VALUE) {
            if (mode == 1073741824) {
                c44301x5.A01 = size;
                if (mode2 != 0) {
                }
                c44301x5.A00 = iCeil;
            }
            if (mode2 == 1073741824) {
                c44301x5.A00 = size2;
                if (mode == 0 || iCeil2 <= size) {
                    c44301x5.A01 = iCeil2;
                    return;
                } else {
                    c44301x5.A01 = size;
                    return;
                }
            }
            if (mode != Integer.MIN_VALUE) {
                if (mode2 != Integer.MIN_VALUE) {
                    return;
                }
                c44301x5.A01 = iCeil2;
                c44301x5.A00 = size2;
                return;
            }
            c44301x5.A01 = size;
            c44301x5.A00 = iCeil;
        }
    }

    public static final void A04(C44301x5 c44301x5, int i, int i2) {
        C24750yX.A0G(c44301x5, 2);
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode == 0) {
            if (mode2 == 0) {
                c44301x5.A01 = 0;
                c44301x5.A00 = 0;
                return;
            }
        } else {
            if (mode == Integer.MIN_VALUE) {
                if (mode2 == Integer.MIN_VALUE) {
                    size = Math.min(size, size2);
                } else if (mode2 != 0) {
                    if (mode2 == 1073741824) {
                        c44301x5.A00 = size2;
                        c44301x5.A01 = Math.min(size, size2);
                        return;
                    }
                }
                c44301x5.A01 = size;
                c44301x5.A00 = size;
                return;
            }
            if (mode == 1073741824) {
                c44301x5.A01 = size;
                if (mode2 == Integer.MIN_VALUE) {
                    size = Math.min(size, size2);
                } else if (mode2 != 0) {
                    if (mode2 == 1073741824) {
                        c44301x5.A00 = size2;
                        return;
                    }
                }
                c44301x5.A00 = size;
                return;
            }
        }
        c44301x5.A00 = size2;
        c44301x5.A01 = size2;
    }

    public static final void A05(C44301x5 c44301x5, int i, int i2, int i3, int i4) {
        C24750yX.A0G(c44301x5, 4);
        c44301x5.A01 = A01(i, i3);
        c44301x5.A00 = A01(i2, i4);
    }
}
