package androidx.core.view.accessibility;

import android.R;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.common.dextricks.Constants;
import com.facebook.common.dextricks.DalvikConstants;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p000X.AbstractC10760Rg;
import p000X.AbstractC11740Vm;
import p000X.AbstractC11750Vn;
import p000X.AnonymousClass001;
import p000X.C0QI;
import p000X.C0QJ;
import p000X.C11680Vg;
import p000X.C11760Vo;
import redex.C$StoreFenceHelper;

/* loaded from: classes.dex */
public final class AccessibilityNodeInfoCompat {
    public int A00 = -1;
    public int A01 = -1;
    public final AccessibilityNodeInfo A02;

    public static String A00(int i) {
        if (i == 1) {
            return "ACTION_FOCUS";
        }
        if (i == 2) {
            return "ACTION_CLEAR_FOCUS";
        }
        switch (i) {
            case 4:
                return "ACTION_SELECT";
            case 8:
                return "ACTION_CLEAR_SELECTION";
            case 16:
                return "ACTION_CLICK";
            case 32:
                return "ACTION_LONG_CLICK";
            case 64:
                return "ACTION_ACCESSIBILITY_FOCUS";
            case 128:
                return "ACTION_CLEAR_ACCESSIBILITY_FOCUS";
            case 256:
                return "ACTION_NEXT_AT_MOVEMENT_GRANULARITY";
            case 512:
                return "ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY";
            case 1024:
                return "ACTION_NEXT_HTML_ELEMENT";
            case EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH /* 2048 */:
                return "ACTION_PREVIOUS_HTML_ELEMENT";
            case 4096:
                return "ACTION_SCROLL_FORWARD";
            case Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED /* 8192 */:
                return "ACTION_SCROLL_BACKWARD";
            case Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET /* 16384 */:
                return "ACTION_COPY";
            case Constants.LOAD_RESULT_PGO /* 32768 */:
                return "ACTION_PASTE";
            case 65536:
                return "ACTION_CUT";
            case 131072:
                return "ACTION_SET_SELECTION";
            case Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED /* 262144 */:
                return "ACTION_EXPAND";
            case Constants.LOAD_RESULT_WITH_VDEX_ODEX /* 524288 */:
                return "ACTION_COLLAPSE";
            case 2097152:
                return "ACTION_SET_TEXT";
            case R.id.accessibilityActionMoveWindow:
                return "ACTION_MOVE_WINDOW";
            case R.id.accessibilityActionScrollInDirection:
                return "ACTION_SCROLL_IN_DIRECTION";
            default:
                switch (i) {
                    case R.id.accessibilityActionShowOnScreen:
                        return "ACTION_SHOW_ON_SCREEN";
                    case R.id.accessibilityActionScrollToPosition:
                        return "ACTION_SCROLL_TO_POSITION";
                    case R.id.accessibilityActionScrollUp:
                        return "ACTION_SCROLL_UP";
                    case R.id.accessibilityActionScrollLeft:
                        return "ACTION_SCROLL_LEFT";
                    case R.id.accessibilityActionScrollDown:
                        return "ACTION_SCROLL_DOWN";
                    case R.id.accessibilityActionScrollRight:
                        return "ACTION_SCROLL_RIGHT";
                    case R.id.accessibilityActionContextClick:
                        return "ACTION_CONTEXT_CLICK";
                    case R.id.accessibilityActionSetProgress:
                        return "ACTION_SET_PROGRESS";
                    default:
                        switch (i) {
                            case R.id.accessibilityActionShowTooltip:
                                return "ACTION_SHOW_TOOLTIP";
                            case R.id.accessibilityActionHideTooltip:
                                return "ACTION_HIDE_TOOLTIP";
                            case R.id.accessibilityActionPageUp:
                                return "ACTION_PAGE_UP";
                            case R.id.accessibilityActionPageDown:
                                return "ACTION_PAGE_DOWN";
                            case R.id.accessibilityActionPageLeft:
                                return "ACTION_PAGE_LEFT";
                            case R.id.accessibilityActionPageRight:
                                return "ACTION_PAGE_RIGHT";
                            case R.id.accessibilityActionPressAndHold:
                                return "ACTION_PRESS_AND_HOLD";
                            default:
                                switch (i) {
                                    case R.id.accessibilityActionImeEnter:
                                        return "ACTION_IME_ENTER";
                                    case R.id.accessibilityActionDragStart:
                                        return "ACTION_DRAG_START";
                                    case R.id.accessibilityActionDragDrop:
                                        return "ACTION_DRAG_DROP";
                                    case R.id.accessibilityActionDragCancel:
                                        return "ACTION_DRAG_CANCEL";
                                    default:
                                        return "ACTION_UNKNOWN";
                                }
                        }
                }
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && (obj instanceof AccessibilityNodeInfoCompat)) {
                AccessibilityNodeInfoCompat accessibilityNodeInfoCompat = (AccessibilityNodeInfoCompat) obj;
                AccessibilityNodeInfo accessibilityNodeInfo = this.A02;
                AccessibilityNodeInfo accessibilityNodeInfo2 = accessibilityNodeInfoCompat.A02;
                if (accessibilityNodeInfo == null) {
                    if (accessibilityNodeInfo2 == null) {
                    }
                } else if (!accessibilityNodeInfo.equals(accessibilityNodeInfo2)) {
                    return false;
                }
                if (this.A01 != accessibilityNodeInfoCompat.A01 || this.A00 != accessibilityNodeInfoCompat.A00) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }

    private ArrayList A01(String str) {
        AccessibilityNodeInfo accessibilityNodeInfo = this.A02;
        ArrayList<Integer> integerArrayList = accessibilityNodeInfo.getExtras().getIntegerArrayList(str);
        if (integerArrayList != null) {
            return integerArrayList;
        }
        ArrayList<Integer> arrayListA0t = AnonymousClass001.A0t();
        accessibilityNodeInfo.getExtras().putIntegerArrayList(str, arrayListA0t);
        return arrayListA0t;
    }

    public static void A02(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, int i, boolean z) {
        Bundle extras = accessibilityNodeInfoCompat.A02.getExtras();
        if (extras != null) {
            int i2 = extras.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (i ^ (-1));
            if (!z) {
                i = 0;
            }
            extras.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", i | i2);
        }
    }

    private boolean A03(int i) {
        Bundle extras = this.A02.getExtras();
        return extras != null && (extras.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & i) == i;
    }

    public CharSequence A04() {
        int i = Build.VERSION.SDK_INT;
        AccessibilityNodeInfo accessibilityNodeInfo = this.A02;
        return i >= 30 ? AbstractC11740Vm.A00(accessibilityNodeInfo) : accessibilityNodeInfo.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY");
    }

    public CharSequence A05() {
        if (!(!A01("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").isEmpty())) {
            return this.A02.getText();
        }
        ArrayList arrayListA01 = A01("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
        ArrayList arrayListA012 = A01("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
        ArrayList arrayListA013 = A01("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
        ArrayList arrayListA014 = A01("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
        AccessibilityNodeInfo accessibilityNodeInfo = this.A02;
        SpannableString spannableString = new SpannableString(TextUtils.substring(accessibilityNodeInfo.getText(), 0, accessibilityNodeInfo.getText().length()));
        for (int i = 0; i < arrayListA01.size(); i++) {
            int iA01 = AnonymousClass001.A01(arrayListA014.get(i));
            int i2 = accessibilityNodeInfo.getExtras().getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY");
            C11680Vg c11680Vg = new C11680Vg();
            c11680Vg.A01 = iA01;
            c11680Vg.A02 = this;
            c11680Vg.A00 = i2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            spannableString.setSpan(c11680Vg, AnonymousClass001.A01(arrayListA01.get(i)), AnonymousClass001.A01(arrayListA012.get(i)), AnonymousClass001.A01(arrayListA013.get(i)));
        }
        return spannableString;
    }

    public List A06() {
        List<AccessibilityNodeInfo.AccessibilityAction> actionList = this.A02.getActionList();
        if (actionList == null) {
            return Collections.emptyList();
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        int size = actionList.size();
        for (int i = 0; i < size; i++) {
            arrayListA0t.add(new C0QJ(null, null, null, actionList.get(i), 0));
        }
        return arrayListA0t;
    }

    public void A07() {
        this.A02.setCollectionInfo(null);
    }

    public void A08(int i) {
        this.A02.addAction(i);
    }

    public void A09(long j) {
        int i = Build.VERSION.SDK_INT;
        AccessibilityNodeInfo accessibilityNodeInfo = this.A02;
        if (i >= 34) {
            C0QI.A03(accessibilityNodeInfo, j);
        } else {
            accessibilityNodeInfo.getExtras().putLong("androidx.view.accessibility.AccessibilityNodeInfoCompat.MIN_DURATION_BETWEEN_CONTENT_CHANGES_KEY", j);
        }
    }

    @NeverInline
    public void A0A(C0QJ c0qj) {
        this.A02.addAction((AccessibilityNodeInfo.AccessibilityAction) c0qj.A03);
    }

    public void A0B(C0QJ c0qj) {
        this.A02.removeAction((AccessibilityNodeInfo.AccessibilityAction) c0qj.A03);
    }

    public void A0C(CharSequence charSequence) {
        this.A02.setClassName(charSequence);
    }

    public void A0D(CharSequence charSequence) {
        int i = Build.VERSION.SDK_INT;
        AccessibilityNodeInfo accessibilityNodeInfo = this.A02;
        if (i >= 34) {
            C0QI.A04(accessibilityNodeInfo, charSequence);
        } else {
            accessibilityNodeInfo.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.CONTAINER_TITLE_KEY", charSequence);
        }
    }

    public void A0E(CharSequence charSequence) {
        this.A02.setContentDescription(charSequence);
    }

    public void A0F(CharSequence charSequence) {
        this.A02.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", charSequence);
    }

    public void A0G(CharSequence charSequence) {
        int i = Build.VERSION.SDK_INT;
        AccessibilityNodeInfo accessibilityNodeInfo = this.A02;
        if (i >= 30) {
            AbstractC11740Vm.A01(accessibilityNodeInfo, charSequence);
        } else {
            accessibilityNodeInfo.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", charSequence);
        }
    }

    public void A0H(Object obj) {
        this.A02.setCollectionItemInfo((AccessibilityNodeInfo.CollectionItemInfo) ((C11760Vo) obj).A00);
    }

    public void A0I(boolean z) {
        if (Build.VERSION.SDK_INT >= 34) {
            C0QI.A05(this.A02, z);
        } else {
            A02(this, 64, z);
        }
    }

    public void A0J(boolean z) {
        this.A02.setCheckable(z);
    }

    public void A0K(boolean z) {
        this.A02.setChecked(z);
    }

    public void A0L(boolean z) {
        this.A02.setClickable(z);
    }

    public void A0M(boolean z) {
        if (Build.VERSION.SDK_INT >= 34) {
            C0QI.A06(this.A02, z);
        } else {
            A02(this, 32, z);
        }
    }

    public boolean A0N() {
        return Build.VERSION.SDK_INT >= 34 ? C0QI.A07(this.A02) : A03(32);
    }

    public int hashCode() {
        AccessibilityNodeInfo accessibilityNodeInfo = this.A02;
        if (accessibilityNodeInfo == null) {
            return 0;
        }
        return accessibilityNodeInfo.hashCode();
    }

    public AccessibilityNodeInfoCompat(AccessibilityNodeInfo accessibilityNodeInfo) {
        this.A02 = accessibilityNodeInfo;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(super.toString());
        Rect rect = new Rect();
        AccessibilityNodeInfo accessibilityNodeInfo = this.A02;
        accessibilityNodeInfo.getBoundsInParent(rect);
        sbA0k.append(AnonymousClass001.A0Z(rect, "; boundsInParent: ", AnonymousClass001.A0k()));
        accessibilityNodeInfo.getBoundsInScreen(rect);
        sbA0k.append(AnonymousClass001.A0Z(rect, "; boundsInScreen: ", AnonymousClass001.A0k()));
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            C0QI.A02(rect, accessibilityNodeInfo);
        } else {
            Rect rect2 = (Rect) accessibilityNodeInfo.getExtras().getParcelable("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOUNDS_IN_WINDOW_KEY");
            if (rect2 != null) {
                rect.set(rect2.left, rect2.top, rect2.right, rect2.bottom);
            }
        }
        sbA0k.append(AnonymousClass001.A0Z(rect, "; boundsInWindow: ", AnonymousClass001.A0k()));
        sbA0k.append("; packageName: ");
        sbA0k.append(accessibilityNodeInfo.getPackageName());
        sbA0k.append("; className: ");
        sbA0k.append(accessibilityNodeInfo.getClassName());
        sbA0k.append("; text: ");
        sbA0k.append(A05());
        sbA0k.append("; error: ");
        sbA0k.append(accessibilityNodeInfo.getError());
        sbA0k.append("; maxTextLength: ");
        sbA0k.append(accessibilityNodeInfo.getMaxTextLength());
        sbA0k.append("; stateDescription: ");
        sbA0k.append(A04());
        sbA0k.append("; contentDescription: ");
        sbA0k.append(accessibilityNodeInfo.getContentDescription());
        sbA0k.append("; tooltipText: ");
        sbA0k.append(accessibilityNodeInfo.getTooltipText());
        sbA0k.append("; viewIdResName: ");
        sbA0k.append(accessibilityNodeInfo.getViewIdResourceName());
        sbA0k.append("; uniqueId: ");
        sbA0k.append(i >= 33 ? AbstractC11750Vn.A00(accessibilityNodeInfo) : accessibilityNodeInfo.getExtras().getString("androidx.view.accessibility.AccessibilityNodeInfoCompat.UNIQUE_ID_KEY"));
        sbA0k.append("; checkable: ");
        sbA0k.append(accessibilityNodeInfo.isCheckable());
        sbA0k.append("; checked: ");
        sbA0k.append(accessibilityNodeInfo.isChecked());
        sbA0k.append("; focusable: ");
        sbA0k.append(accessibilityNodeInfo.isFocusable());
        sbA0k.append("; focused: ");
        sbA0k.append(accessibilityNodeInfo.isFocused());
        sbA0k.append("; selected: ");
        sbA0k.append(accessibilityNodeInfo.isSelected());
        sbA0k.append("; clickable: ");
        sbA0k.append(accessibilityNodeInfo.isClickable());
        sbA0k.append("; longClickable: ");
        sbA0k.append(accessibilityNodeInfo.isLongClickable());
        sbA0k.append("; contextClickable: ");
        sbA0k.append(accessibilityNodeInfo.isContextClickable());
        sbA0k.append("; enabled: ");
        sbA0k.append(accessibilityNodeInfo.isEnabled());
        sbA0k.append("; password: ");
        sbA0k.append(accessibilityNodeInfo.isPassword());
        sbA0k.append(AbstractC10760Rg.A1D("; scrollable: ", accessibilityNodeInfo.isScrollable()));
        sbA0k.append("; containerTitle: ");
        sbA0k.append(i >= 34 ? C0QI.A01(accessibilityNodeInfo) : accessibilityNodeInfo.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.CONTAINER_TITLE_KEY"));
        sbA0k.append("; granularScrollingSupported: ");
        sbA0k.append(A03(67108864));
        sbA0k.append("; importantForAccessibility: ");
        sbA0k.append(accessibilityNodeInfo.isImportantForAccessibility());
        sbA0k.append("; visible: ");
        sbA0k.append(accessibilityNodeInfo.isVisibleToUser());
        sbA0k.append("; isTextSelectable: ");
        sbA0k.append(i >= 33 ? AbstractC11750Vn.A01(accessibilityNodeInfo) : A03(DalvikConstants.FB4A_LINEAR_ALLOC_BUFFER_SIZE));
        sbA0k.append("; accessibilityDataSensitive: ");
        sbA0k.append(i >= 34 ? C0QI.A08(accessibilityNodeInfo) : A03(64));
        sbA0k.append("; [");
        List listA06 = A06();
        for (int i2 = 0; i2 < listA06.size(); i2++) {
            C0QJ c0qj = (C0QJ) listA06.get(i2);
            String strA00 = A00(((AccessibilityNodeInfo.AccessibilityAction) c0qj.A03).getId());
            if (strA00.equals("ACTION_UNKNOWN") && ((AccessibilityNodeInfo.AccessibilityAction) c0qj.A03).getLabel() != null) {
                strA00 = ((AccessibilityNodeInfo.AccessibilityAction) c0qj.A03).getLabel().toString();
            }
            sbA0k.append(strA00);
            if (i2 != listA06.size() - 1) {
                sbA0k.append(", ");
            }
        }
        return AnonymousClass001.A0e("]", sbA0k);
    }
}
