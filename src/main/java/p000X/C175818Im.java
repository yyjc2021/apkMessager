package p000X;

import android.graphics.Rect;
import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.8Im */
/* loaded from: classes5.dex */
public final class C175818Im {
    public float A00;
    public float A01;
    public int A03;
    public long A04;
    public Rect A05;
    public InterfaceC22292AjF A06;
    public ThreadKey A07;
    public AbstractC198729aC A08;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public Set A0A = new HashSet();
    public int A02 = 1;
    public String A09 = "";

    @NeverInline
    public void A00(AbstractC198729aC abstractC198729aC) {
        this.A08 = abstractC198729aC;
        if (abstractC198729aC == null) {
            C2N6.A07(abstractC198729aC, "callScreenLayout");
            throw C0RU.createAndThrow();
        }
        if (this.A0A.contains("callScreenLayout")) {
            return;
        }
        HashSet hashSet = new HashSet(this.A0A);
        this.A0A = hashSet;
        hashSet.add("callScreenLayout");
    }
}
