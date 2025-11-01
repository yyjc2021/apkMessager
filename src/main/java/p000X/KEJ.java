package p000X;

import android.net.Uri;
import com.google.common.collect.ArrayListMultimap;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes8.dex */
public final class KEJ implements InterfaceC44308KuT {
    public C42113Jvg A00;
    public final C4G6 A01 = new ArrayListMultimap();

    @NeverInline
    public final void A00(C40859JVl c40859JVl, J3V j3v) {
        if (c40859JVl == null || j3v == null) {
            return;
        }
        C4G6 c4g6 = this.A01;
        Uri uri = j3v.A01;
        if (c4g6.AI5(uri, c40859JVl)) {
            return;
        }
        c4g6.Cjv(uri, c40859JVl);
        C42113Jvg c42113Jvg = this.A00;
        if (c42113Jvg != null) {
            Set set = c42113Jvg.A09;
            if (set.contains(this)) {
                return;
            }
            set.add(this);
        }
    }

    public final void A01(J3V j3v) {
        C24750yX.A0G(j3v, 0);
        Uri uri = j3v.A01;
        C42113Jvg c42113Jvg = this.A00;
        if (c42113Jvg != null) {
            c42113Jvg.A06();
            Collection<C40859JVl> collectionAWR = this.A01.AWR(uri);
            if (collectionAWR != null) {
                for (C40859JVl c40859JVl : collectionAWR) {
                    C40768JRn c40768JRn = new C40768JRn();
                    Integer num = C0RG.A01;
                    C24750yX.A0G(num, 0);
                    c40768JRn.A02 = num;
                    c40768JRn.A01 = !c42113Jvg.A03 ? 0 : C42113Jvg.A00(c42113Jvg).getDuration();
                    c40768JRn.A00 = c42113Jvg.A05();
                    c40859JVl.A00(c40768JRn);
                }
            }
        }
    }

    public final boolean A02(J3V j3v) {
        Uri uri;
        C24750yX.A0G(j3v, 0);
        Uri uri2 = j3v.A01;
        C42113Jvg c42113Jvg = this.A00;
        if (c42113Jvg == null) {
            return false;
        }
        C24750yX.A0G(uri2, 0);
        return c42113Jvg.A03 && c42113Jvg.A01 == C0RG.A01 && (uri = c42113Jvg.A00) != null && uri.equals(uri2);
    }

    public final boolean A03(J3V j3v) {
        Uri uri;
        Uri uri2;
        C24750yX.A0G(j3v, 0);
        Uri uri3 = j3v.A01;
        C42113Jvg c42113Jvg = this.A00;
        if (c42113Jvg == null) {
            return false;
        }
        C24750yX.A0G(uri3, 0);
        if (!c42113Jvg.A03 || !C42113Jvg.A00(c42113Jvg).isPlaying() || (uri2 = c42113Jvg.A00) == null || !uri2.equals(uri3)) {
            C42113Jvg c42113Jvg2 = this.A00;
            C24750yX.A0F(c42113Jvg2);
            if (!c42113Jvg2.A03 || c42113Jvg2.A01 != C0RG.A0N || (uri = c42113Jvg2.A00) == null || !uri.equals(uri3)) {
                return false;
            }
        }
        return true;
    }

    @Override // p000X.InterfaceC44308KuT
    public void CVB(Uri uri, C40768JRn c40768JRn) throws IllegalStateException {
        C42113Jvg c42113Jvg;
        Collection collectionAWR = this.A01.AWR(uri);
        if (collectionAWR.isEmpty()) {
            Integer num = c40768JRn.A02;
            if ((num == C0RG.A00 || num == C0RG.A0N) && (c42113Jvg = this.A00) != null) {
                c42113Jvg.A07();
                return;
            }
            return;
        }
        C42113Jvg c42113Jvg2 = this.A00;
        int iA05 = c42113Jvg2 != null ? c42113Jvg2.A05() : 0;
        C42113Jvg c42113Jvg3 = this.A00;
        int duration = c42113Jvg3 != null ? !c42113Jvg3.A03 ? 0 : C42113Jvg.A00(c42113Jvg3).getDuration() : 0;
        c40768JRn.A00 = iA05;
        c40768JRn.A01 = duration;
        Iterator it = collectionAWR.iterator();
        while (it.hasNext()) {
            ((C40859JVl) it.next()).A00(c40768JRn);
        }
    }
}
