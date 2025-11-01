package p000X;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.HdZ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36805HdZ extends C0U5 {
    public static final Map A05;
    public static final Map A06;
    public static final Map A07;
    public static final Map A08;
    public int A00;
    public final L02 A01;
    public final L02 A02;
    public final C118825ig A03;
    public final Map A04;

    static {
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("button", "android.widget.Button");
        mapA0w.put("checkbox", "android.widget.CompoundButton");
        mapA0w.put("checked_text_view", "android.widget.CheckedTextView");
        mapA0w.put("drop_down_list", "android.widget.Spinner");
        mapA0w.put("edit_text", "android.widget.EditText");
        mapA0w.put("grid", "android.widget.GridView");
        mapA0w.put("image", "android.widget.ImageView");
        mapA0w.put("list", "android.widget.AbsListView");
        mapA0w.put("pager", "androidx.viewpager.widget.ViewPager");
        mapA0w.put("radio_button", "android.widget.RadioButton");
        mapA0w.put("seek_control", "android.widget.SeekBar");
        mapA0w.put("switch", "android.widget.Switch");
        mapA0w.put("tab_bar", "android.widget.TabWidget");
        mapA0w.put("toggle_button", "android.widget.ToggleButton");
        mapA0w.put("view_group", "android.view.ViewGroup");
        mapA0w.put("web_view", "android.webkit.WebView");
        mapA0w.put("progress_bar", "android.widget.ProgressBar");
        mapA0w.put("action_bar_tab", "android.app.ActionBar$Tab");
        mapA0w.put("drawer_layout", "androidx.drawerlayout.widget.DrawerLayout");
        mapA0w.put("sliding_drawer", "android.widget.SlidingDrawer");
        mapA0w.put("icon_menu", "com.android.internal.view.menu.IconMenuView");
        mapA0w.put("toast", "android.widget.Toast$TN");
        mapA0w.put("alert_dialog", "android.app.AlertDialog");
        mapA0w.put("date_picker_dialog", "android.app.DatePickerDialog");
        mapA0w.put("time_picker_dialog", "android.app.TimePickerDialog");
        mapA0w.put("date_picker", "android.widget.DatePicker");
        mapA0w.put("time_picker", "android.widget.TimePicker");
        mapA0w.put("number_picker", "android.widget.NumberPicker");
        mapA0w.put("scroll_view", "android.widget.ScrollView");
        mapA0w.put("horizontal_scroll_view", "android.widget.HorizontalScrollView");
        mapA0w.put("keyboard_key", "android.inputmethodservice.Keyboard$Key");
        mapA0w.put("none", "");
        A08 = Collections.unmodifiableMap(mapA0w);
        HashMap mapA0w2 = AnonymousClass001.A0w();
        mapA0w2.put("click", A00(C0QJ.A08));
        mapA0w2.put("long_click", A00(C0QJ.A0L));
        mapA0w2.put("scroll_forward", A00(C0QJ.A0Z));
        mapA0w2.put("scroll_backward", A00(C0QJ.A0X));
        mapA0w2.put("expand", A00(C0QJ.A0H));
        mapA0w2.put("collapse", A00(C0QJ.A09));
        mapA0w2.put("dismiss", A00(C0QJ.A0D));
        mapA0w2.put("scroll_up", A00(C0QJ.A0e));
        mapA0w2.put("scroll_left", A00(C0QJ.A0b));
        mapA0w2.put("scroll_down", A00(C0QJ.A0Y));
        mapA0w2.put("scroll_right", A00(C0QJ.A0c));
        mapA0w2.put("custom", AbstractC22354AkF.A0r());
        A05 = Collections.unmodifiableMap(mapA0w2);
        HashMap mapA0w3 = AnonymousClass001.A0w();
        Integer numA0s = AbstractC22354AkF.A0s();
        mapA0w3.put("percent", numA0s);
        Integer numA0m = AbstractC36436HSr.A0m();
        mapA0w3.put("float", numA0m);
        Integer numA10 = AbstractC93734aB.A10();
        mapA0w3.put("int", numA10);
        A07 = Collections.unmodifiableMap(mapA0w3);
        HashMap mapA0w4 = AnonymousClass001.A0w();
        mapA0w4.put("none", numA10);
        mapA0w4.put("single", numA0m);
        mapA0w4.put("multiple", numA0s);
        A06 = Collections.unmodifiableMap(mapA0w4);
    }

    public C36805HdZ(L02 l02, L02 l022, C118825ig c118825ig) {
        this.A00 = 1056964608;
        this.A01 = l02;
        this.A02 = l022;
        this.A03 = c118825ig;
        HashMap map = new HashMap();
        List<L02> listAeZ = l02.AeZ(55);
        if (listAeZ != null && !listAeZ.isEmpty()) {
            for (L02 l023 : listAeZ) {
                String string = l023.getString(35);
                String string2 = l023.getString(36);
                InterfaceC44543KyP interfaceC44543KyPAnO = l023.AnO(38);
                if (string != null) {
                    Map map2 = A05;
                    if (map2.containsKey(string)) {
                        int iIntValue = ((Number) map2.get(string)).intValue();
                        if (map2.containsKey("custom") && iIntValue == ((Number) map2.get("custom")).intValue()) {
                            iIntValue = this.A00;
                            this.A00 = iIntValue + 1;
                        }
                        Integer numValueOf = Integer.valueOf(iIntValue);
                        J40 j40 = new J40();
                        j40.A02 = string2;
                        j40.A00 = iIntValue;
                        j40.A01 = interfaceC44543KyPAnO;
                        map.put(numValueOf, j40);
                    }
                }
            }
        }
        this.A04 = map;
    }

    public static Integer A00(C0QJ c0qj) {
        return Integer.valueOf(((AccessibilityNodeInfo.AccessibilityAction) c0qj.A03).getId());
    }

    @Override // p000X.C0U5
    public boolean A0W(View view, int i, Bundle bundle) {
        InterfaceC44543KyP interfaceC44543KyP;
        J40 j40 = (J40) AbstractC93744aC.A0h(this.A04, i);
        if (j40 == null || (interfaceC44543KyP = j40.A01) == null) {
            return super.A0W(view, i, bundle);
        }
        L02 l02 = this.A02;
        C36443HSz c36443HSz = new C36443HSz();
        c36443HSz.A04(l02, 0);
        Object objA01 = AbstractC36766Hcw.A01(l02, this.A03, C36443HSz.A00(c36443HSz), interfaceC44543KyP);
        if ((objA01 instanceof Number) || (objA01 instanceof Boolean)) {
            return AbstractC36841HeB.A01(objA01);
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(objA01 != null ? "Got a non-boolean result while evaluating action " : "Got a null result while evaluating action ");
        AbstractC36971HgL.A02("bk.components.AndroidNativeAccessibilityExtension", AbstractC93734aB.A1A(sbA0k, i));
        return false;
    }

    @Override // p000X.C0U5
    public void A0Z(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        Number numberA0m;
        Number numberA0m2;
        super.A0Z(view, accessibilityNodeInfoCompat);
        L02 l02 = this.A01;
        boolean z = l02.getBoolean(41, false);
        boolean z2 = l02.getBoolean(49, false);
        boolean z3 = l02.getBoolean(51, false);
        boolean z4 = l02.getBoolean(36, false);
        String string = l02.getString(50);
        String string2 = l02.getString(45);
        String string3 = l02.getString(46);
        String string4 = l02.getString(58);
        String string5 = l02.getString(57);
        String string6 = l02.getString(67);
        String string7 = l02.getString(66);
        L02 l02B0l = l02.B0l(52);
        L02 l02B0l2 = l02.B0l(53);
        L02 l02B0l3 = l02.B0l(54);
        if (l02B0l != null) {
            String string8 = l02B0l.getString(40);
            float fAp7 = l02B0l.Ap7(38, -1.0f);
            float fAp72 = l02B0l.Ap7(36, -1.0f);
            float fAp73 = l02B0l.Ap7(35, -1.0f);
            if (fAp7 >= 0.0f && fAp73 >= 0.0f && fAp72 >= 0.0f && (numberA0m2 = C18N.A0m(string8, A07)) != null) {
                accessibilityNodeInfoCompat.A02.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(numberA0m2.intValue(), fAp7, fAp72, fAp73));
            }
        }
        if (l02B0l2 != null) {
            int i = l02B0l2.getInt(35, -1);
            int i2 = l02B0l2.getInt(38, -1);
            boolean z5 = l02B0l2.getBoolean(36, false);
            String strBGC = l02B0l2.BGC(40, "none");
            if (i >= -1 && i2 >= -1 && (numberA0m = C18N.A0m(strBGC, A06)) != null) {
                accessibilityNodeInfoCompat.A02.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(i2, i, z5, numberA0m.intValue()));
            }
        }
        if (l02B0l3 != null) {
            int i3 = l02B0l3.getInt(35, -1);
            int i4 = l02B0l3.getInt(38, -1);
            int i5 = l02B0l3.getInt(36, -1);
            int i6 = l02B0l3.getInt(40, -1);
            if (i3 >= 0 && i4 >= 0 && i5 >= 0 && i6 >= 0) {
                accessibilityNodeInfoCompat.A0H(C11760Vo.A00(i4, i6, i3, i5, z, z2));
            }
        }
        Iterator itA0u = C18O.A0u(this.A04);
        while (itA0u.hasNext()) {
            J40 j40 = (J40) itA0u.next();
            int i7 = j40.A00;
            Map map = A05;
            if (map.containsKey("click") && i7 == AnonymousClass001.A01(map.get("click"))) {
                accessibilityNodeInfoCompat.A0L(true);
            } else if (map.containsKey("long_click") && i7 == AnonymousClass001.A01(map.get("long_click"))) {
                accessibilityNodeInfoCompat.A02.setLongClickable(true);
            }
            String str = j40.A02;
            if (str != null) {
                accessibilityNodeInfoCompat.A0A(new C0QJ(i7, str));
            } else {
                accessibilityNodeInfoCompat.A08(i7);
            }
        }
        if (z3) {
            accessibilityNodeInfoCompat.A0J(true);
            accessibilityNodeInfoCompat.A0K(z4);
        }
        if (string != null) {
            accessibilityNodeInfoCompat.A02.setTooltipText(string);
        }
        if (string2 != null && !string2.equals("none")) {
            Map map2 = A08;
            if (map2.containsKey(string2)) {
                accessibilityNodeInfoCompat.A0C((CharSequence) map2.get(string2));
            }
        }
        if (string3 != null) {
            accessibilityNodeInfoCompat.A0F(string3);
        }
        if (string4 != null) {
            accessibilityNodeInfoCompat.A0G(string4);
        }
        if (string5 != null && !string5.isEmpty()) {
            AccessibilityNodeInfo accessibilityNodeInfo = accessibilityNodeInfoCompat.A02;
            accessibilityNodeInfo.setContentInvalid(true);
            accessibilityNodeInfo.setError(string5);
        }
        if (string6 != null) {
            accessibilityNodeInfoCompat.A02.setPaneTitle(string6);
        }
        if (string7 != null) {
            accessibilityNodeInfoCompat.A0D(string7);
        }
    }
}
