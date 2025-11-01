package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.lang.reflect.Field;

/* renamed from: X.K5s, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42390K5s implements InterfaceC76603fc {
    public Field A00;
    public final C41850JqV A01 = (C41850JqV) C272118f.A01(115041);
    public final JCE A02 = (JCE) C272118f.A01(115040);

    @Override // p000X.InterfaceC76603fc
    public /* bridge */ /* synthetic */ void ANs(Bundle bundle, Object obj) throws NoSuchFieldException, Resources.NotFoundException, SecurityException {
        String resourceName;
        String strA0P;
        String string;
        Bundle bundleA0G;
        String resourceName2;
        String strA0P2;
        String resourcePackageName;
        String str;
        String strA0n;
        View view = (View) obj;
        boolean zA0Q = C24750yX.A0Q(0, view, bundle);
        bundle.putString(AbstractC93724aA.A00(32), AnonymousClass001.A0Y(view));
        Context contextA0B = AbstractC93734aB.A0B(view);
        int id = view.getId();
        if (id == -1) {
            strA0P = "NoId";
        } else {
            try {
                resourceName = contextA0B.getResources().getResourceName(id);
                C24750yX.A0F(resourceName);
            } catch (Resources.NotFoundException unused) {
                resourceName = "IdNotFound";
            }
            strA0P = AbstractC10760Rg.A0P(resourceName, ':', id);
        }
        bundle.putString("id", strA0P);
        int visibility = view.getVisibility();
        bundle.putString("visibility", visibility != 0 ? visibility != 4 ? visibility != 8 ? "Unknown" : "GONE" : "INVISIBLE" : "VISIBLE");
        int left = view.getLeft();
        int top = view.getTop();
        int right = view.getRight();
        int bottom = view.getBottom();
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("[l:%d t:%d, r:%d b:%d] [w:%d, h:%d]", Integer.valueOf(left), Integer.valueOf(top), Integer.valueOf(right), Integer.valueOf(bottom), Integer.valueOf(right - left), Integer.valueOf(bottom - top));
        C24750yX.A0C(strLocaleSafe);
        bundle.putString("local_bounds", strLocaleSafe);
        int[] iArrA1Z = AbstractC36435HSq.A1Z();
        view.getLocationOnScreen(iArrA1Z);
        int i = iArrA1Z[0];
        int i2 = iArrA1Z[zA0Q ? 1 : 0];
        int width = view.getWidth();
        int height = view.getHeight();
        String strLocaleSafe2 = StringFormatUtil.formatStrLocaleSafe("[l:%d t:%d, r:%d b:%d] [w:%d, h:%d]", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i + width), Integer.valueOf(i2 + height), Integer.valueOf(width), Integer.valueOf(height));
        C24750yX.A0C(strLocaleSafe2);
        bundle.putString("global_bounds", strLocaleSafe2);
        String strLocaleSafe3 = StringFormatUtil.formatStrLocaleSafe(C18M.A00(890), Integer.valueOf(view.getPaddingLeft()), Integer.valueOf(view.getPaddingTop()), Integer.valueOf(view.getPaddingRight()), Integer.valueOf(view.getPaddingBottom()));
        C24750yX.A0C(strLocaleSafe3);
        bundle.putString("padding", strLocaleSafe3);
        if ((view instanceof InterfaceC09770Mn) || (view instanceof HorizontalScrollView)) {
            String strLocaleSafe4 = StringFormatUtil.formatStrLocaleSafe("[x:%d y:%d]", Integer.valueOf(view.getScrollX()), Integer.valueOf(view.getScrollY()));
            C24750yX.A0C(strLocaleSafe4);
            bundle.putString("scroll_position", strLocaleSafe4);
        }
        Drawable background = view.getBackground();
        if (background == null) {
            string = StrictModeDI.empty;
        } else if (background instanceof ColorDrawable) {
            String hexString = Integer.toHexString(((ColorDrawable) background).getColor());
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append(background);
            string = C18P.A0n(":0x", hexString, sbA0k);
        } else {
            string = background.toString();
        }
        bundle.putString("background", string);
        C41850JqV c41850JqV = this.A01;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            bundleA0G = null;
        } else {
            bundleA0G = C18N.A0G();
            bundleA0G.putString("type", AnonymousClass001.A0Y(layoutParams));
            int i3 = layoutParams.height;
            bundleA0G.putString(Property.ICON_TEXT_FIT_HEIGHT, i3 != -2 ? i3 != -1 ? String.valueOf(i3) : "MATCH_PARENT" : "WRAP_CONTENT");
            int i4 = layoutParams.width;
            bundleA0G.putString(Property.ICON_TEXT_FIT_WIDTH, i4 != -2 ? i4 != -1 ? String.valueOf(i4) : "MATCH_PARENT" : "WRAP_CONTENT");
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                Bundle bundle2 = new Bundle(4);
                bundle2.putInt("left", marginLayoutParams.leftMargin);
                bundle2.putInt("top", marginLayoutParams.topMargin);
                bundle2.putInt("right", marginLayoutParams.rightMargin);
                bundle2.putInt("bottom", marginLayoutParams.bottomMargin);
                bundleA0G.putBundle("margins", bundle2);
            }
            if (layoutParams instanceof LinearLayout.LayoutParams) {
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                bundleA0G.putString("gravity", C41850JqV.A00(layoutParams2.gravity));
                bundleA0G.putFloat("weight", layoutParams2.weight);
            }
            if (layoutParams instanceof RelativeLayout.LayoutParams) {
                Bundle bundleA0G2 = C18N.A0G();
                int[] rules = ((RelativeLayout.LayoutParams) layoutParams).getRules();
                int length = rules.length - 1;
                for (int i5 = 0; i5 < length; i5++) {
                    int i6 = rules[i5];
                    if (i6 != 0) {
                        String str2 = C41850JqV.A02[i5];
                        if (i6 == -1) {
                            strA0P2 = "true";
                        } else {
                            Context context = c41850JqV.A00;
                            C24750yX.A0B(context);
                            int i7 = rules[i5];
                            if (i7 == -1) {
                                strA0P2 = "NoId";
                            } else {
                                try {
                                    resourceName2 = context.getResources().getResourceName(i7);
                                    C24750yX.A0F(resourceName2);
                                } catch (Resources.NotFoundException unused2) {
                                    resourceName2 = "IdNotFound";
                                }
                                strA0P2 = AbstractC10760Rg.A0P(resourceName2, ':', i7);
                            }
                        }
                        bundleA0G2.putString(str2, strA0P2);
                    }
                }
                if (bundleA0G2.isEmpty()) {
                    bundleA0G2 = null;
                }
                bundleA0G.putBundle("rules", bundleA0G2);
            }
            if (layoutParams instanceof FrameLayout.LayoutParams) {
                bundleA0G.putString("gravity", C41850JqV.A00(((FrameLayout.LayoutParams) layoutParams).gravity));
            }
        }
        bundle.putBundle("layout_params", bundleA0G);
        Bundle bundleA0G3 = C18N.A0G();
        try {
            if (this.A00 == null) {
                Field declaredField = View.class.getDeclaredField("mKeyedTags");
                this.A00 = declaredField;
                if (declaredField != null) {
                    declaredField.setAccessible(zA0Q);
                }
            }
        } catch (NoSuchFieldException unused3) {
        }
        Resources resources = view.getResources();
        Field field = this.A00;
        SparseArray sparseArray = (SparseArray) (field != null ? field.get(view) : null);
        if (sparseArray != null) {
            int size = sparseArray.size();
            for (int i8 = 0; i8 < size; i8++) {
                int iKeyAt = sparseArray.keyAt(i8);
                if (resources == null) {
                    try {
                        strA0n = AbstractC10760Rg.A0N(Integer.toHexString(iKeyAt), '#');
                    } catch (Resources.NotFoundException unused4) {
                        strA0n = AbstractC10760Rg.A0N(Integer.toHexString(iKeyAt), '#');
                    }
                } else {
                    if (((iKeyAt >>> 24) & 255) == 127) {
                        resourcePackageName = "";
                        str = "";
                    } else {
                        resourcePackageName = resources.getResourcePackageName(iKeyAt);
                        str = ":";
                    }
                    String resourceTypeName = resources.getResourceTypeName(iKeyAt);
                    String resourceEntryName = resources.getResourceEntryName(iKeyAt);
                    StringBuilder sb = new StringBuilder(resourcePackageName.length() + 1 + str.length() + resourceTypeName.length() + 1 + resourceEntryName.length());
                    AnonymousClass001.A1F("@", resourcePackageName, str, sb);
                    sb.append(resourceTypeName);
                    strA0n = C18P.A0n("/", resourceEntryName, sb);
                    C24750yX.A0C(strA0n);
                }
                Object objValueAt = sparseArray.valueAt(i8);
                bundleA0G3.putString(strA0n, objValueAt != null ? objValueAt.toString() : null);
            }
        }
        bundle.putBundle("keyed_tags", bundleA0G3);
    }

    @Override // p000X.InterfaceC76603fc
    public Class AYO() {
        return View.class;
    }
}
