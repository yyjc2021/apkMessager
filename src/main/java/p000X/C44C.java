package p000X;

import android.util.Log;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;

/* renamed from: X.44C */
/* loaded from: classes3.dex */
public abstract class C44C {
    public static final List A0J = Collections.emptyList();
    public int A00;
    public C4K7 A08;
    public RecyclerView A0C;
    public WeakReference A0D;
    public final View A0I;
    public int A04 = -1;
    public int A02 = -1;
    public long A07 = -1;
    public int A01 = -1;
    public int A05 = -1;
    public C44C A0A = null;
    public C44C A0B = null;
    public List A0E = null;
    public List A0F = null;
    public int A0H = 0;
    public C43591vq A09 = null;
    public boolean A0G = false;
    public int A06 = 0;
    public int A03 = -1;

    public C44C(View view) {
        if (view == null) {
            throw AnonymousClass001.A0L("itemView may not be null");
        }
        this.A0I = view;
    }

    public final int A02() {
        RecyclerView recyclerView = this.A0C;
        if (recyclerView == null) {
            return -1;
        }
        return recyclerView.A0h(this);
    }

    public final int A03() {
        RecyclerView recyclerView;
        C4K7 c4k7;
        int iA0h;
        C4K7 c4k72 = this.A08;
        if (c4k72 == null || (recyclerView = this.A0C) == null || (c4k7 = recyclerView.A0H) == null || (iA0h = recyclerView.A0h(this)) == -1 || c4k72 != c4k7) {
            return -1;
        }
        return iA0h;
    }

    public List A04() {
        List list;
        return ((this.A00 & 1024) != 0 || (list = this.A0E) == null || list.size() == 0) ? A0J : this.A0F;
    }

    public void A05() {
        float f = RecyclerView.A1F;
        this.A00 = 0;
        this.A04 = -1;
        this.A02 = -1;
        this.A07 = -1L;
        this.A05 = -1;
        this.A0H = 0;
        this.A0A = null;
        this.A0B = null;
        List list = this.A0E;
        if (list != null) {
            list.clear();
        }
        this.A00 &= -1025;
        this.A06 = 0;
        this.A03 = -1;
        if (this.A0D != null) {
            RecyclerView.A0Q(this);
        }
    }

    public void A06(int i, boolean z) {
        if (this.A02 == -1) {
            this.A02 = this.A04;
        }
        int i2 = this.A05;
        if (i2 == -1) {
            i2 = this.A04;
            this.A05 = i2;
        }
        if (z) {
            this.A05 = i2 + i;
        }
        this.A04 += i;
        View view = this.A0I;
        if (view.getLayoutParams() != null) {
            ((C46R) view.getLayoutParams()).A01 = true;
        }
    }

    public final void A07(boolean z) {
        int i;
        int i2 = this.A0H;
        int i3 = i2 + 1;
        if (z) {
            i3 = i2 - 1;
        }
        this.A0H = i3;
        if (i3 < 0) {
            this.A0H = 0;
            float f = RecyclerView.A1F;
            Log.e("View", AnonymousClass001.A0Z(this, "isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for ", AnonymousClass001.A0k()));
        } else if (z) {
            if (i3 == 0) {
                i = this.A00 & (-17);
                this.A00 = i;
            }
        } else if (i3 == 1) {
            i = this.A00 | 16;
            this.A00 = i;
        }
        float f2 = RecyclerView.A1F;
    }

    public boolean A08() {
        return (this.A00 & 8) != 0;
    }

    public boolean A09() {
        return (this.A00 & 128) != 0;
    }

    public String toString() {
        Class<?> cls = getClass();
        StringBuilder sbA0n = AnonymousClass001.A0n(cls.isAnonymousClass() ? "ViewHolder" : cls.getSimpleName());
        sbA0n.append("{");
        C18N.A1Q(sbA0n, hashCode());
        sbA0n.append(" position=");
        sbA0n.append(this.A04);
        sbA0n.append(" id=");
        sbA0n.append(this.A07);
        sbA0n.append(", oldPos=");
        sbA0n.append(this.A02);
        sbA0n.append(", pLpos:");
        sbA0n.append(this.A05);
        StringBuilder sb = new StringBuilder(sbA0n.toString());
        if (this.A09 != null) {
            sb.append(" scrap ");
            sb.append(this.A0G ? "[changeScrap]" : "[attachedScrap]");
        }
        int i = this.A00;
        if ((i & 4) != 0) {
            sb.append(" invalid");
        }
        if ((i & 1) == 0) {
            sb.append(" unbound");
        }
        if ((i & 2) != 0) {
            sb.append(" update");
        }
        if (A08()) {
            sb.append(" removed");
        }
        if (A09()) {
            sb.append(" ignored");
        }
        if ((i & 256) != 0) {
            sb.append(" tmpDetached");
        }
        if ((i & 16) != 0 || this.A0I.hasTransientState()) {
            sb.append(AbstractC10760Rg.A0i(" not recyclable(", ")", this.A0H));
        }
        int i2 = this.A00;
        if ((i2 & 512) != 0 || (i2 & 4) != 0) {
            sb.append(" undefined adapter position");
        }
        if (this.A0I.getParent() == null) {
            sb.append(" no parent");
        }
        return AnonymousClass001.A0e("}", sb);
    }
}
