package p000X;

import android.app.Activity;
import android.os.Handler;
import android.view.Window;
import android.widget.ImageView;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.widget.CustomRelativeLayout;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.Ijy, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39229Ijy extends CustomRelativeLayout {
    public static final C41116JcP A0P = new C41116JcP();
    public Activity A00;
    public Handler A01;
    public Window.OnFrameMetricsAvailableListener A02;
    public ImageView A03;
    public C273418w A04;
    public FbTextView A05;
    public JFX A06;
    public C167227rv A07;
    public C39140IhC A08;
    public C39140IhC A09;
    public C39141IhD A0A;
    public C39141IhD A0B;
    public C39141IhD A0C;
    public String A0D;
    public Map A0E;
    public Map A0F;
    public Set A0G;
    public TreeSet A0H;
    public AtomicReference A0I;
    public AtomicReference A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A00(String str, String str2) {
        boolean z;
        if (!C24750yX.areEqual(str, "sr") || str2 == null) {
            z = false;
        } else {
            z = true;
            if (!str2.equals("Y")) {
            }
        }
        return C24750yX.areEqual(str, "Format") || C24750yX.areEqual(str, "mos") || C24750yX.areEqual(str, "csvqm") || C24750yX.areEqual(str, "uuMos") || C24750yX.areEqual(str, "uumos_cs") || z;
    }

    public final void A0E() {
        C273418w.A07(this.A04).A06(new RunnableC43190KaY(AbstractC36439HSu.A0H(this), this));
    }

    public final void A0F(String str, String str2) {
        C24750yX.A0G(str, 0);
        if (this.A0N) {
            TreeSet treeSet = this.A0H;
            if (!treeSet.isEmpty() && !treeSet.contains(str)) {
                return;
            }
        }
        if (this.A0N || !(str.equals("PlayerState") || str.equals(AbstractC165597oP.A00(371)))) {
            this.A0E.put(str, str2);
        }
    }

    public final void A0G(String str, String str2) {
        if (!this.A0M || A00(str, str2)) {
            A0F(str, str2);
            A0E();
        }
    }
}
