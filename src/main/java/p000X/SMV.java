package p000X;

import android.graphics.Rect;
import android.graphics.Region;
import android.os.Build;
import android.os.Parcel;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageView;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.facebook.navigation.tabbar.glyph.BadgableGlyphView;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public class SMV extends NMM {
    public static final InterfaceC50541OXp A01 = new C59241Tkk(8);
    public AccessibilityNodeInfo A00;

    public SMV(View view, NMM nmm) {
        super(view, nmm);
        A0T();
        A0V();
        A0U();
    }

    public Rect A09() {
        Rect rectA0Y = AbstractC36435HSq.A0Y();
        A0D().getBoundsInScreen(rectA0Y);
        return rectA0Y;
    }

    public AccessibilityNodeInfo A0D() {
        if (this.A00 == null) {
            View view = super.A00;
            AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(view);
            this.A00 = accessibilityNodeInfoObtain;
            view.onInitializeAccessibilityNodeInfo(accessibilityNodeInfoObtain);
        }
        return this.A00;
    }

    public AccessibilityNodeInfoCompat A0F() {
        if (this.A00 == null) {
            View view = super.A00;
            AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(view);
            this.A00 = accessibilityNodeInfoObtain;
            view.onInitializeAccessibilityNodeInfo(accessibilityNodeInfoObtain);
        }
        return new AccessibilityNodeInfoCompat(this.A00);
    }

    public NMM A0H() {
        ViewParent parentForAccessibility = super.A00.getParentForAccessibility();
        if (parentForAccessibility != null) {
            for (NMM nmmA0Z = A0Z(); nmmA0Z != null && nmmA0Z.A0i().contains(SUN.VIEW); nmmA0Z = nmmA0Z.A0Z()) {
                if (nmmA0Z.A0X() == parentForAccessibility) {
                    return nmmA0Z;
                }
            }
        }
        return null;
    }

    public Sfd A0J() {
        AccessibilityNodeInfo.CollectionInfo collectionInfo = A0F().A02.getCollectionInfo();
        if (collectionInfo == null) {
            return null;
        }
        int rowCount = collectionInfo.getRowCount();
        int columnCount = collectionInfo.getColumnCount();
        Sfd sfd = new Sfd();
        sfd.A01 = rowCount;
        sfd.A00 = columnCount;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return sfd;
    }

    public C57143Sgv A0L() {
        AccessibilityNodeInfo.RangeInfo rangeInfo = A0F().A02.getRangeInfo();
        if (rangeInfo == null) {
            return null;
        }
        rangeInfo.getType();
        float min = rangeInfo.getMin();
        float max = rangeInfo.getMax();
        float current = rangeInfo.getCurrent();
        C57143Sgv c57143Sgv = new C57143Sgv();
        c57143Sgv.A02 = min;
        c57143Sgv.A01 = max;
        c57143Sgv.A00 = current;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c57143Sgv;
    }

    public static String A0N(CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        return charSequence.toString();
    }

    public static ArrayList A0P(AccessibilityNodeInfo.TouchDelegateInfo touchDelegateInfo) {
        Parcel parcelObtain = Parcel.obtain();
        touchDelegateInfo.writeToParcel(parcelObtain, 0);
        parcelObtain.setDataPosition(0);
        int i = parcelObtain.readInt();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (int i2 = 0; i2 < i; i2++) {
            Region region = (Region) Region.CREATOR.createFromParcel(parcelObtain);
            long j = parcelObtain.readLong();
            if (!region.isEmpty()) {
                Rect bounds = region.getBounds();
                Long lValueOf = Long.valueOf(j);
                SX7 sx7 = SX7.A1Q;
                C57144Sgw c57144Sgw = new C57144Sgw();
                c57144Sgw.A00 = bounds;
                c57144Sgw.A02 = lValueOf;
                c57144Sgw.A01 = sx7;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0t.add(c57144Sgw);
            }
        }
        return arrayListA0t;
    }

    private List A0Q() {
        Class cls = (Class) A0d().A00(SX7.A0C);
        return Collections.singletonList(cls == null ? AbstractC10760Rg.A0k("<null class data for ", AnonymousClass001.A0X(this), ">") : cls.getName());
    }

    public List A0R() throws NoSuchFieldException, SecurityException {
        TouchDelegate touchDelegate = super.A00.getTouchDelegate();
        if (touchDelegate == null) {
            return Collections.emptyList();
        }
        if (Build.VERSION.SDK_INT >= 29) {
            return A0P(touchDelegate.getTouchDelegateInfo());
        }
        Field declaredField = TouchDelegate.class.getDeclaredField("mBounds");
        declaredField.setAccessible(true);
        Rect rect = (Rect) declaredField.get(touchDelegate);
        TouchDelegate.class.getDeclaredField(AbstractC36434HSp.A00(116)).setAccessible(true);
        Long lValueOf = Long.valueOf(System.identityHashCode(r0.get(touchDelegate)));
        SX7 sx7 = SX7.A1T;
        C57144Sgw c57144Sgw = new C57144Sgw();
        c57144Sgw.A00 = rect;
        c57144Sgw.A02 = lValueOf;
        c57144Sgw.A01 = sx7;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return Collections.singletonList(c57144Sgw);
    }

    private void A0T() {
        TC5 tc5A0u = A0c().A0u();
        NFD nfd = this.A04;
        CallableC59793Txl.A02(nfd, SX7.A05, this, 63);
        CallableC59793Txl.A02(nfd, SX7.A0C, this, 62);
        CallableC56303Rzv.A01(nfd, SX7.A0G, tc5A0u, this, 10);
        CallableC59793Txl.A02(nfd, SX7.A0S, this, 61);
        CallableC59793Txl.A02(nfd, SX7.A0T, this, 60);
        CallableC59793Txl.A02(nfd, SX7.A0U, this, 58);
        CallableC59793Txl.A02(nfd, SX7.A0V, this, 57);
        CallableC59793Txl.A02(nfd, SX7.A0W, this, 56);
        CallableC59793Txl.A02(nfd, SX7.A0n, this, 55);
        CallableC59793Txl.A02(nfd, SX7.A0X, this, 54);
        CallableC59793Txl.A02(nfd, SX7.A0b, this, 53);
        CallableC59793Txl.A02(nfd, SX7.A0c, this, 52);
        CallableC59793Txl.A02(nfd, SX7.A0l, this, 51);
        CallableC59793Txl.A02(nfd, SX7.A0d, this, 50);
        CallableC59793Txl.A02(nfd, SX7.A0f, this, 49);
        CallableC59793Txl.A02(nfd, SX7.A0j, this, 47);
        CallableC59793Txl.A02(nfd, SX7.A0p, this, 46);
        CallableC59793Txl.A02(nfd, SX7.A0o, this, 45);
        CallableC59793Txl.A02(nfd, SX7.A0r, this, 44);
        CallableC59793Txl.A02(nfd, SX7.A0e, this, 43);
        CallableC59793Txl.A02(nfd, SX7.A0Y, this, 42);
        CallableC59793Txl.A02(nfd, SX7.A0h, this, 41);
        CallableC59793Txl.A02(nfd, SX7.A0g, this, 40);
        CallableC59793Txl.A02(nfd, SX7.A0i, this, 39);
        CallableC59793Txl.A02(nfd, SX7.A0k, this, 38);
        CallableC59793Txl.A02(nfd, SX7.A0m, this, 37);
        CallableC59793Txl.A02(nfd, SX7.A0q, this, 36);
        CallableC59793Txl.A02(nfd, SX7.A0s, this, 35);
        CallableC59793Txl.A02(nfd, SX7.A0t, this, 34);
        CallableC59793Txl.A02(nfd, SX7.A1Z, this, 33);
        CallableC59793Txl.A02(nfd, SX7.A1a, this, 32);
        CallableC59793Txl.A02(nfd, SX7.A0Z, this, 31);
        CallableC59793Txl.A02(nfd, SX7.A0a, this, 30);
        CallableC59793Txl.A02(nfd, SX7.A1Q, this, 29);
        CallableC59793Txl.A02(nfd, SX7.A1R, this, 28);
        CallableC59793Txl.A02(nfd, SX7.A1S, this, 69);
        CallableC59793Txl.A02(nfd, SX7.A1T, this, 68);
        CallableC59793Txl.A02(nfd, SX7.A1U, this, 67);
        CallableC59793Txl.A02(nfd, SX7.A1V, this, 66);
        CallableC59793Txl.A02(nfd, SX7.A1W, this, 65);
        CallableC59793Txl.A02(nfd, SX7.A1Y, this, 64);
        CallableC59793Txl.A02(nfd, SX7.A1X, this, 59);
        CallableC59793Txl.A02(nfd, SX7.A1b, this, 48);
    }

    private void A0U() {
        NFD nfd = this.A04;
        SX7 sx7 = SX7.A0C;
        Set set = nfd.A03;
        set.add(sx7);
        set.add(SX7.A1C);
        set.add(SX7.A1R);
    }

    private void A0V() {
        this.A06.add(SUN.VIEW);
    }

    @Override // p000X.NMM
    public Rect A0n() {
        return new Rect((Rect) A0d().A00(SX7.A1R));
    }

    @Override // p000X.NMM
    public Rect A0o() {
        Rect rect = (Rect) A0d().A00(SX7.A1R);
        return rect == null ? AbstractC36435HSq.A0Y() : new Rect(0, 0, rect.width(), rect.height());
    }

    @Override // p000X.NMM
    public String A0p() {
        return (String) C18N.A0p(A0Q());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.NMM
    public List A0q() {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        View view = super.A00;
        arrayListA0t.add(view.getBackground());
        A0c().A0u();
        arrayListA0t.add(view instanceof InterfaceC44112KrI ? ((BadgableGlyphView) ((InterfaceC44112KrI) view)).A00 : view instanceof ImageView ? ((ImageView) view).getDrawable() : null);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                arrayListA0t.add(viewGroup.getChildAt(i));
            }
        }
        return arrayListA0t;
    }

    @Override // p000X.NMM
    public boolean A0r() {
        return true;
    }
}
