package p000X;

import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.TextView;
import com.facebook.endtoend.EndToEnd;
import com.facebook.orca.R;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import org.json.JSONException;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NPP {
    public static NPP A05;
    public static final String[] A06 = {"RCTextView", "GlyphView", "PreparedLayoutTextView"};
    public static final Method[] A07 = new Method[3];
    public Method A00;
    public Method A01;
    public final N0C A03 = new N0C();
    public final C47911MqM A02 = new C47911MqM();
    public final C47710Mmv A04 = new C47710Mmv(this);

    public static WebView A00(View view) {
        if (view instanceof WebView) {
            return (WebView) view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            WebView webViewA00 = A00(viewGroup.getChildAt(i));
            if (webViewA00 != null) {
                return webViewA00;
            }
        }
        return null;
    }

    public static String A01(CharSequence charSequence, int i) {
        String strReplace = "";
        if (charSequence != null && charSequence.length() >= 1) {
            strReplace = charSequence.toString().replace(" \n", " ").replace("\n", " ").replace("\"", "");
            if (charSequence.length() > i) {
                return AbstractC10760Rg.A0Z(strReplace.substring(0, i), "...");
            }
        }
        return strReplace;
    }

    public static void A02(View view, PrintWriter printWriter) {
        Object tag = view.getTag(R.id._name_removed__res_0x7f0b167f);
        if (tag == null) {
            tag = view.getTag();
        }
        if (tag instanceof String) {
            String str = (String) tag;
            if (str.length() > 0) {
                printWriter.print(" app:tag/");
                printWriter.print(str.replace(' ', '_'));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0188 A[Catch: Exception -> 0x018c, TRY_LEAVE, TryCatch #1 {Exception -> 0x018c, blocks: (B:64:0x0139, B:66:0x013f, B:69:0x0153, B:76:0x0165, B:77:0x0169, B:78:0x0188), top: B:179:0x0139 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A03(View view, PrintWriter printWriter, String str, int i, int i2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) throws JSONException, IllegalAccessException, NoSuchMethodException, InstantiationException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        String str2;
        Object objNewInstance;
        ViewGroup viewGroup;
        int childCount;
        String string;
        Object tag;
        String str3;
        printWriter.print(str);
        if (view == null) {
            printWriter.println(StrictModeDI.empty);
            return;
        }
        Class<?> cls = view.getClass();
        printWriter.print(cls.getName());
        printWriter.print("{");
        printWriter.print(Integer.toHexString(view.hashCode()));
        printWriter.print(" ");
        int visibility = view.getVisibility();
        String str4 = "V";
        if (visibility != 0) {
            if (visibility == 4) {
                str3 = "I";
            } else if (visibility != 8) {
                printWriter.print(".");
            } else {
                str3 = "G";
            }
            printWriter.print(str3);
        } else {
            printWriter.print("V");
        }
        printWriter.print(view.isFocusable() ? "F" : ".");
        printWriter.print(view.isEnabled() ? "E" : ".");
        printWriter.print(".");
        if (view.isHorizontalScrollBarEnabled() || view.canScrollHorizontally(-1)) {
            str2 = "H";
        } else {
            str2 = ".";
            if (view.canScrollHorizontally(1)) {
            }
        }
        printWriter.print(str2);
        if (!view.isVerticalScrollBarEnabled() && !view.canScrollVertically(-1) && !view.canScrollVertically(1)) {
            str4 = ".";
        }
        printWriter.print(str4);
        printWriter.print(view.isClickable() ? "C" : ".");
        printWriter.print(view.isLongClickable() ? "L" : ".");
        printWriter.print(" ");
        printWriter.print(view.isFocused() ? "F" : ".");
        printWriter.print(view.isSelected() ? "S" : ".");
        printWriter.print(view.isHovered() ? "H" : ".");
        printWriter.print(view.isActivated() ? "A" : ".");
        printWriter.print(view.isDirty() ? "D" : ".");
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        printWriter.print(" ");
        printWriter.print(iArr[0] - i);
        printWriter.print(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
        printWriter.print(iArr[1] - i2);
        printWriter.print("-");
        printWriter.print((iArr[0] + view.getWidth()) - i);
        printWriter.print(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
        printWriter.print((iArr[1] + view.getHeight()) - i2);
        try {
            int id = view.getId();
            if (id != -1) {
                printWriter.append(" #");
                printWriter.append((CharSequence) Integer.toHexString(id));
                Resources resources = view.getResources();
                if (id <= 0 || resources == null) {
                    A02(view, printWriter);
                } else {
                    int i3 = (-16777216) & id;
                    String resourcePackageName = i3 != 16777216 ? i3 != 2130706432 ? resources.getResourcePackageName(id) : "app" : "android";
                    printWriter.print(" ");
                    printWriter.print(resourcePackageName);
                    printWriter.print(":");
                    printWriter.print(resources.getResourceTypeName(id));
                    printWriter.print("/");
                    printWriter.print(resources.getResourceEntryName(id));
                }
            }
        } catch (Exception unused) {
            A02(view, printWriter);
        }
        try {
            if (view instanceof TextView) {
                string = ((TextView) view).getText().toString();
            } else {
                String simpleName = cls.getSimpleName();
                String[] strArr = A06;
                int i4 = 0;
                while (true) {
                    if (simpleName.equals(strArr[i4])) {
                        int i5 = 0;
                        while (true) {
                            string = null;
                            if (i5 >= 3) {
                                break;
                            }
                            if (simpleName.equals(strArr[i5])) {
                                Method[] methodArr = A07;
                                if (methodArr[i5] == null) {
                                    methodArr[i5] = cls.getDeclaredMethod("getText", null);
                                }
                                Object objInvoke = methodArr[i5].invoke(view, null);
                                if (objInvoke != null) {
                                    string = objInvoke.toString();
                                }
                            } else {
                                i5++;
                            }
                        }
                    } else {
                        i4++;
                        if (i4 >= 3) {
                            CharSequence contentDescription = view.getContentDescription();
                            string = (contentDescription == null || z5) ? null : contentDescription.toString();
                            if (TextUtils.isEmpty(string) && (tag = view.getTag()) != null) {
                                string = tag.toString().trim();
                            }
                        }
                    }
                }
            }
            if (!TextUtils.isEmpty(string)) {
                printWriter.print(" text=\"");
                printWriter.print(A01(string, 600));
                printWriter.print("\"");
            }
        } catch (Exception unused2) {
        }
        if (z2) {
            AbstractC41941Js8.A01(view, printWriter);
        }
        printWriter.println("}");
        Class<?> superclass = cls;
        while (true) {
            if (!superclass.getName().equals("com.facebook.litho.BaseMountingView")) {
                superclass = superclass.getSuperclass();
                if (superclass == null) {
                    break;
                }
            } else {
                boolean z6 = Boolean.parseBoolean(EndToEnd.A01("exclude_litho_props", true, true));
                if (z2) {
                    boolean z7 = z6 ? false : true;
                    try {
                        if (this.A01 == null) {
                            this.A01 = Class.forName("com.facebook.litho.LithoViewTestHelper").getDeclaredMethod("viewToStringForE2E", View.class, Integer.TYPE, Boolean.TYPE, Class.forName("com.facebook.litho.DebugComponentDescriptionHelper$ExtraDescription"));
                        }
                        if (z3) {
                            try {
                                objNewInstance = Class.forName("com.facebook.analytics.adslogging.context.trackingnodedumper.LogContextTrackingNodeDumper").newInstance();
                            } catch (Exception unused3) {
                            }
                            Method method = this.A01;
                            Integer numValueOf = Integer.valueOf((str.length() / 2) + 1);
                            if (objNewInstance != null) {
                                z7 = false;
                            }
                            printWriter.append((CharSequence) method.invoke(null, view, numValueOf, Boolean.valueOf(z7), objNewInstance));
                        } else {
                            objNewInstance = null;
                            Method method2 = this.A01;
                            Integer numValueOf2 = Integer.valueOf((str.length() / 2) + 1);
                            if (objNewInstance != null) {
                            }
                            printWriter.append((CharSequence) method2.invoke(null, view, numValueOf2, Boolean.valueOf(z7), objNewInstance));
                        }
                    } catch (Exception e) {
                        printWriter.append((CharSequence) str).append("Failed litho view sub hierarch dump: ").append((CharSequence) A01(e.getMessage(), 100)).println();
                    }
                }
            }
        }
        if (z4) {
            Class<?>[] interfaces = cls.getInterfaces();
            int length = interfaces.length;
            int i6 = 0;
            while (true) {
                if (i6 >= length) {
                    break;
                }
                if (interfaces[i6].getName().equals("androidx.compose.ui.platform.ViewRootForTest")) {
                    String strA0Z = AbstractC10760Rg.A0Z(str, "  ");
                    C47710Mmv c47710Mmv = this.A04;
                    try {
                        Method method3 = this.A00;
                        if (method3 == null) {
                            Class<?> cls2 = Class.forName("com.facebook.compose.dumpsys.ComposeDumpHelper");
                            Class cls3 = Integer.TYPE;
                            Class cls4 = Boolean.TYPE;
                            method3 = cls2.getMethod("dump", PrintWriter.class, View.class, String.class, cls3, cls3, cls4, cls4, cls4, C47710Mmv.class);
                            this.A00 = method3;
                        }
                        Object objInvoke2 = method3.invoke(null, printWriter, view, strA0Z, Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(z3), c47710Mmv);
                        if (!(objInvoke2 instanceof Boolean)) {
                            return;
                        }
                        if (AnonymousClass001.A1U(objInvoke2)) {
                            return;
                        }
                    } catch (Exception unused4) {
                    }
                } else {
                    i6++;
                }
            }
        }
        WebView webViewA00 = view instanceof WebView ? (WebView) view : A00(view);
        if (z && webViewA00 != null) {
            C47911MqM c47911MqM = this.A02;
            C48152Mul c48152Mul = new C48152Mul();
            c48152Mul.A04 = String.format("%s{%s}", AnonymousClass001.A0Y(webViewA00), Integer.toHexString(webViewA00.hashCode()));
            int[] iArr2 = C48152Mul.A05;
            webViewA00.getLocationOnScreen(iArr2);
            c48152Mul.A01 = iArr2[0];
            c48152Mul.A02 = iArr2[1];
            c48152Mul.A03 = webViewA00.getWidth();
            c48152Mul.A00 = webViewA00.getHeight();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c47911MqM.A01.add(c48152Mul);
            webViewA00.evaluateJavascript(String.format("(function() {  try {    const leftOf = %d;    const topOf = %d;    const density = %f;    const elements = Array.from(document.querySelectorAll('body, body *'));    for (const el of elements) {      const rect = el.getBoundingClientRect();      const left = Math.round(leftOf + rect.left * density);      const top = Math.round(topOf + rect.top * density);      const width = Math.round(rect.width * density);      const height = Math.round(rect.height * density);      el.setAttribute('data-rect', `${left},${top},${width},${height}`);      const style = window.getComputedStyle(el);      const hidden = style.display === 'none' || style.visibility !== 'visible' || el.getAttribute('hidden') === 'true';      const disabled = el.disabled || el.getAttribute('aria-disabled') === 'true';      const focused = el === document.activeElement;      if (hidden || disabled || focused) {        el.setAttribute('data-flag', `${hidden ? 'H' : ''}${disabled ? 'D' : ''}${focused ? 'F' : ''}`);      } else {        el.removeAttribute('data-flag');      }    }    document.activeElement.setAttribute('focused', 'true');    const doc = document.cloneNode(true);    for (const el of Array.from(doc.querySelectorAll('script, link'))) {      el.remove();    }    for (const el of Array.from(doc.querySelectorAll('*'))) {      el.removeAttribute('class');    }    return doc.getElementsByTagName('body')[0].outerHTML.trim();  } catch (e) {    return 'Failed: ' + e;  }})();", Integer.valueOf(c48152Mul.A01), Integer.valueOf(c48152Mul.A02), Float.valueOf(webViewA00.getResources().getDisplayMetrics().scaledDensity)), new C48837Nbo(c48152Mul, c47911MqM));
        }
        if (!(view instanceof ViewGroup) || (childCount = (viewGroup = (ViewGroup) view).getChildCount()) <= 0) {
            return;
        }
        String strA0Z2 = AbstractC10760Rg.A0Z(str, "  ");
        int[] iArr3 = new int[2];
        view.getLocationOnScreen(iArr3);
        int i7 = 0;
        do {
            A03(viewGroup.getChildAt(i7), printWriter, strA0Z2, iArr3[0], iArr3[1], z, z2, z3, z4, z5);
            i7++;
        } while (i7 < childCount);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A04(PrintWriter printWriter, String str, String[] strArr) {
        int length;
        StringBuilder sbA0n;
        String string;
        if (strArr != null && (length = strArr.length) > 0) {
            String str2 = strArr[0];
            if ("e2e".equals(str2)) {
                NPP npp = A05;
                if (npp == null) {
                    npp = new NPP();
                    A05 = npp;
                }
                printWriter.println("JEST_E2E_DUMPSYS_HELPER");
                printWriter.println(AbstractC10760Rg.A0Z("ENDPOINT ", C19510oB.A01()));
                printWriter.print(str);
                printWriter.println("Top Level Window View Hierarchy:");
                boolean zA05 = A05("all-roots", strArr);
                boolean zA052 = A05("top-root", strArr);
                boolean zA053 = A05("webview", strArr);
                boolean zA054 = A05("jpc", strArr);
                boolean zA055 = A05("props", strArr);
                if (zA055) {
                    boolean z = A05("tracking", strArr);
                    boolean zA056 = A05("ignore-cd-for-text", strArr);
                    try {
                        ArrayList arrayListA00 = npp.A03.A00();
                        if (arrayListA00 != null && !arrayListA00.isEmpty()) {
                            Collections.reverse(arrayListA00);
                            Iterator it = arrayListA00.iterator();
                            WindowManager.LayoutParams layoutParams = null;
                            while (it.hasNext()) {
                                MQQ mqq = (MQQ) it.next();
                                View view = mqq.A00;
                                if (view.getVisibility() == 0) {
                                    if (!zA05 && layoutParams != null && Math.abs(mqq.A01.type - layoutParams.type) != 1) {
                                        break;
                                    }
                                    npp.A03(view, printWriter, AbstractC10760Rg.A0Z(str, "  "), 0, 0, zA053, zA055, z, zA054, zA056);
                                    layoutParams = mqq.A01;
                                    if (zA052) {
                                        break;
                                    }
                                }
                            }
                            C47911MqM c47911MqM = npp.A02;
                            try {
                                for (C48152Mul c48152Mul : c47911MqM.A01) {
                                    String strA0c = AnonymousClass001.A0c(c48152Mul.A04, c47911MqM.A00);
                                    if (strA0c != null) {
                                        printWriter.print("WebView HTML for ");
                                        printWriter.print(c48152Mul);
                                        printWriter.println(":");
                                        String strReplace = strA0c.replace("\\u003C", "<").replace("\\n", "").replace("\\\"", "\"");
                                        printWriter.println(String.format("<html id=\"%s\" data-rect=\"%d,%d,%d,%d\">%s</html>", c48152Mul.A04, Integer.valueOf(c48152Mul.A01), Integer.valueOf(c48152Mul.A02), Integer.valueOf(c48152Mul.A03), Integer.valueOf(c48152Mul.A00), strReplace.substring(1, AbstractC44810L6p.A03(strReplace, 1))));
                                    }
                                }
                            } catch (Exception unused) {
                            }
                            c47911MqM.A01.clear();
                            c47911MqM.A00.clear();
                            return true;
                        }
                    } catch (Exception e) {
                        sbA0n = AnonymousClass001.A0k();
                        sbA0n.append("Failure in view hierarchy dump: ");
                        string = e.getMessage();
                    }
                }
                return true;
            }
            if ("uiqr".equals(str2)) {
                if (length < 2 || !"extract-uiqr-view-hierarchy".equals(strArr[1])) {
                    sbA0n = AnonymousClass001.A0n(str);
                    sbA0n.append("Unknown UIQR command: ");
                    string = length > 1 ? strArr[1] : "none";
                } else {
                    printWriter.println(AbstractC10760Rg.A0Z(str, "UIQR Extract View Hierarchy command received"));
                    printWriter.println(AbstractC10760Rg.A0k(str, "Arguments: ", Arrays.toString(strArr)));
                    try {
                        printWriter.println(AbstractC10760Rg.A0Z(str, "Starting UIQR view hierarchy extraction for current screen"));
                        printWriter.println(AbstractC10760Rg.A0Z(str, "UIQR extractor not registered. This likely means the UIQR module is not initialized or not included in this build."));
                        return true;
                    } catch (Exception e2) {
                        printWriter.println(AbstractC10760Rg.A0k(str, "Error extracting view hierarchy: ", e2.getMessage()));
                        sbA0n = AnonymousClass001.A0n(str);
                        sbA0n.append("Stack trace: ");
                        string = Arrays.toString(e2.getStackTrace());
                    }
                }
            }
            printWriter.println(AnonymousClass001.A0e(string, sbA0n));
            return true;
        }
        return false;
    }

    public static boolean A05(String str, String[] strArr) {
        for (String str2 : strArr) {
            if (str.equalsIgnoreCase(str2)) {
                return true;
            }
        }
        return false;
    }
}
