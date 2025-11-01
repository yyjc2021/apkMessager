package p000X;

import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.io.PrintWriter;
import java.lang.reflect.Field;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.Js8 */
/* loaded from: classes8.dex */
public abstract class AbstractC41941Js8 {
    public static Field A00;

    static {
        try {
            Field declaredField = View.class.getDeclaredField("mKeyedTags");
            A00 = declaredField;
            declaredField.setAccessible(true);
        } catch (NoSuchFieldException unused) {
        }
    }

    public static JSONObject A00(View view) throws JSONException, NoSuchFieldException, Resources.NotFoundException, SecurityException {
        String strA0Z;
        String resourcePackageName;
        String str;
        try {
            if (A00 == null) {
                Field declaredField = View.class.getDeclaredField("mKeyedTags");
                A00 = declaredField;
                declaredField.setAccessible(true);
            }
            SparseArray sparseArray = (SparseArray) A00.get(view);
            if (sparseArray != null && sparseArray.size() > 0) {
                JSONObject jSONObjectA15 = AnonymousClass001.A15();
                try {
                    int size = sparseArray.size();
                    for (int i = 0; i < size; i++) {
                        Resources resources = view.getResources();
                        int iKeyAt = sparseArray.keyAt(i);
                        if (resources == null) {
                            try {
                                strA0Z = AbstractC10760Rg.A0Z("#", Integer.toHexString(iKeyAt));
                            } catch (Resources.NotFoundException unused) {
                                strA0Z = AbstractC10760Rg.A0Z("#", Integer.toHexString(iKeyAt));
                            }
                        } else {
                            if (((iKeyAt >>> 24) & 255) != 127) {
                                resourcePackageName = resources.getResourcePackageName(iKeyAt);
                                str = ":";
                            } else {
                                resourcePackageName = "";
                                str = "";
                            }
                            String resourceTypeName = resources.getResourceTypeName(iKeyAt);
                            String resourceEntryName = resources.getResourceEntryName(iKeyAt);
                            StringBuilder sb = new StringBuilder(resourcePackageName.length() + 1 + str.length() + resourceTypeName.length() + 1 + resourceEntryName.length());
                            AnonymousClass001.A1F("@", resourcePackageName, str, sb);
                            sb.append(resourceTypeName);
                            strA0Z = C18P.A0n("/", resourceEntryName, sb);
                        }
                        try {
                            jSONObjectA15.put(strA0Z, sparseArray.valueAt(i));
                        } catch (JSONException unused2) {
                        }
                    }
                } catch (Exception unused3) {
                }
                return jSONObjectA15;
            }
        } catch (Exception unused4) {
        }
        return null;
    }

    public static void A01(View view, PrintWriter printWriter) throws JSONException {
        AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain();
        try {
            view.onInitializeAccessibilityNodeInfo(accessibilityNodeInfoObtain);
            if (accessibilityNodeInfoObtain != null) {
                JSONObject jSONObjectA15 = AnonymousClass001.A15();
                try {
                    if (view instanceof TextView) {
                        TextView textView = (TextView) view;
                        jSONObjectA15.put("textColor", textView.getTextColors().getDefaultColor());
                        jSONObjectA15.put("textSize", textView.getTextSize());
                        jSONObjectA15.put("hint", NPP.A01(textView.getHint(), 100));
                    }
                    JSONObject jSONObjectA00 = A00(view);
                    if (jSONObjectA00 != null) {
                        jSONObjectA15.put("keyedTags", jSONObjectA00);
                    }
                    JSONArray jSONArray = new JSONArray();
                    Iterator<AccessibilityNodeInfo.AccessibilityAction> it = accessibilityNodeInfoObtain.getActionList().iterator();
                    while (it.hasNext()) {
                        String str = (String) it.next().getLabel();
                        if (str != null) {
                            jSONArray.put(NPP.A01(str, 50));
                        }
                    }
                    if (jSONArray.length() > 0) {
                        jSONObjectA15.put("actions", jSONArray);
                    }
                    String strA01 = NPP.A01(accessibilityNodeInfoObtain.getContentDescription(), 50);
                    if (strA01 != null && strA01.length() > 0) {
                        jSONObjectA15.put("content-description", strA01);
                    }
                    JSONObject jSONObjectA152 = AnonymousClass001.A15();
                    Drawable background = view.getBackground();
                    if (background instanceof ColorDrawable) {
                        ColorDrawable colorDrawable = (ColorDrawable) background;
                        jSONObjectA152.put("alpha", colorDrawable.getAlpha()).put("color", colorDrawable.getColor()).put("level", colorDrawable.getLevel()).put("opacity", colorDrawable.getOpacity());
                    }
                    jSONObjectA15.put("accessibility-focused", accessibilityNodeInfoObtain.isAccessibilityFocused()).put("alpha", String.valueOf(view.getAlpha())).put("background", jSONObjectA152).put("checkable", accessibilityNodeInfoObtain.isCheckable()).put("checked", accessibilityNodeInfoObtain.isChecked()).put("class-name", NPP.A01(accessibilityNodeInfoObtain.getClassName(), 50)).put("clickable", accessibilityNodeInfoObtain.isClickable()).put("content-invalid", accessibilityNodeInfoObtain.isContentInvalid()).put("dismissable", accessibilityNodeInfoObtain.isDismissable()).put("editable", accessibilityNodeInfoObtain.isEditable()).put("elevation", String.valueOf(view.getElevation())).put("enabled", accessibilityNodeInfoObtain.isEnabled()).put("focusable", accessibilityNodeInfoObtain.isFocusable()).put("focused", accessibilityNodeInfoObtain.isFocused()).put(Property.ICON_TEXT_FIT_HEIGHT, String.valueOf(view.getHeight())).put("is-layout-requested", view.isLayoutRequested()).put(AbstractC93724aA.A00(1295), accessibilityNodeInfoObtain.isLongClickable()).put("multiline", accessibilityNodeInfoObtain.isMultiLine()).put("measured-height", String.valueOf(view.getMeasuredWidth())).put("measured-width", String.valueOf(view.getMeasuredHeight())).put("password", accessibilityNodeInfoObtain.isPassword()).put("scrollable", accessibilityNodeInfoObtain.isScrollable()).put("selected", accessibilityNodeInfoObtain.isSelected()).put("translation-x", String.valueOf(view.getTranslationX())).put("translation-y", String.valueOf(view.getTranslationY())).put("visible-to-user", accessibilityNodeInfoObtain.isVisibleToUser()).put(Property.ICON_TEXT_FIT_WIDTH, String.valueOf(view.getWidth()));
                    A02(accessibilityNodeInfoObtain, jSONObjectA15);
                } catch (Exception e) {
                    try {
                        jSONObjectA15.put("DUMP-ERROR", NPP.A01(e.getMessage(), 50));
                    } catch (JSONException unused) {
                    }
                }
                printWriter.append(" props=\"").append((CharSequence) jSONObjectA15.toString()).append("\"");
            }
        } catch (NullPointerException unused2) {
            if (accessibilityNodeInfoObtain != null) {
                accessibilityNodeInfoObtain.recycle();
            }
        }
    }

    public static void A02(AccessibilityNodeInfo accessibilityNodeInfo, JSONObject jSONObject) throws JSONException {
        jSONObject.put("context-clickable", accessibilityNodeInfo.isContextClickable()).put("drawing-order", accessibilityNodeInfo.getDrawingOrder()).put("important-for-accessibility", accessibilityNodeInfo.isImportantForAccessibility());
    }
}
