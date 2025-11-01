package p000X;

import android.content.Context;
import android.graphics.Point;
import android.view.accessibility.AccessibilityManager;
import com.facebook.litho.ComponentsSystrace;
import java.util.ArrayList;
import java.util.Set;

/* renamed from: X.2Gi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC49572Gi {
    /* JADX WARN: Removed duplicated region for block: B:25:0x008a A[Catch: all -> 0x02c3, TryCatch #2 {all -> 0x02c3, blocks: (B:3:0x001a, B:4:0x0020, B:6:0x0026, B:7:0x0027, B:9:0x0030, B:11:0x0034, B:12:0x0038, B:17:0x004e, B:20:0x0056, B:22:0x0062, B:24:0x006c, B:25:0x008a, B:27:0x0095, B:28:0x00c4, B:30:0x00d3, B:31:0x00dc, B:33:0x00f3, B:99:0x02c2, B:36:0x0105, B:38:0x0130, B:53:0x0199, B:55:0x01b4, B:76:0x0250, B:78:0x026b, B:96:0x02a2, B:98:0x02bd, B:92:0x0298, B:34:0x00f7, B:14:0x0045, B:39:0x0132, B:41:0x0139, B:43:0x014e, B:44:0x015f, B:47:0x017b, B:50:0x0182, B:52:0x0196, B:88:0x0291, B:89:0x0295, B:56:0x01bb, B:58:0x01c8, B:60:0x01ce, B:74:0x0245, B:83:0x027b, B:85:0x0281, B:87:0x028c), top: B:108:0x001a, inners: #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C2HB A00(InterfaceC44806L6l interfaceC44806L6l, C2HB c2hb, C2G5 c2g5, C4BD c4bd, C20H c20h, int i, int i2, long j) {
        Set c81863qz;
        ArrayList arrayList;
        C2HB c2hbA02;
        ArrayList arrayList2;
        C24750yX.A0G(c2g5, 0);
        C24750yX.A0G(c20h, 4);
        boolean zBc3 = ComponentsSystrace.A00.Bc3();
        C41681s6 c41681s6 = c2g5.A02;
        C29G c29g = c2g5.A03;
        try {
            C20I c20i = c20h.A03;
            C20K c20k = c20i.A00;
            synchronized (c20k) {
                try {
                    c20k.A00.add(c20i);
                } catch (Throwable th) {
                    throw th;
                }
            }
            boolean zA00 = AbstractC466123i.A00(c41681s6);
            C2GX c2gx = null;
            if (zA00) {
                c81863qz = new C81863qz(AbstractC81853qy.A00(c2hb != null ? c2hb.A09.A0O : null, c2g5.A08, true));
            } else {
                c81863qz = C18170lm.A00;
            }
            if (zA00 && c81863qz.isEmpty() && c2hb != null) {
                C2G5 c2g52 = c2hb.A0A;
                if (C24750yX.areEqual(c29g, c2g52.A03)) {
                    C2I8 c2i8 = c2hb.A09;
                    long j2 = c2i8.A04;
                    C49502Gb c49502Gb = C49502Gb.$redex_init_class;
                    if (j == j2) {
                        c20h.A06(c2g52.A01, c41681s6, null, true);
                        c2hbA02 = new C2HB(c2i8, c2g5, c20h, c2hb.A0E, i, c2hb.A07, c2hb.A0F);
                    }
                }
            } else {
                AbstractC45231yj.A06.addAndGet(1L);
                if (zBc3) {
                    C1GB c1gb = c2g5.A01;
                    String strA0Z = AbstractC10760Rg.A0Z("layoutTree:", c1gb.getSimpleName());
                    C24750yX.A0G(strA0Z, 0);
                    C4Lt c4LtABL = ComponentsSystrace.A00.ABL(strA0Z);
                    c4LtABL.A9U("treeId", i2);
                    c4LtABL.A9U("rootId", c1gb.mId);
                    c4LtABL.A9T(C49502Gb.A04(j), "sizeConstraints");
                    c4LtABL.flush();
                }
                Object andSet = c2g5.A09.getAndSet(C466223j.A04);
                C24750yX.A0C(andSet);
                C466223j c466223j = (C466223j) andSet;
                C49592Gk c49592Gk = c2hb != null ? new C49592Gk(c2hb.A0E) : new C49592Gk(null);
                C466223j c466223j2 = new C466223j(c466223j);
                int i3 = c2g5.A01.mId;
                Context context = c41681s6.A0C;
                Object systemService = context.getSystemService("accessibility");
                if (systemService == null) {
                    C24750yX.A0K(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
                    throw C0RU.createAndThrow();
                }
                C49602Gl c49602Gl = new C49602Gl(c41681s6, interfaceC44806L6l, c466223j2, c4bd, c20h, c49592Gk, c81863qz, i2, i, i3, C466423l.A01((AccessibilityManager) systemService));
                ThreadLocal threadLocal = c41681s6.A0F;
                C4D3 c4d3 = (C4D3) threadLocal.get();
                C20F c20f = c41681s6.A0D;
                if (c20f == null) {
                    throw AnonymousClass001.A0P("State provider is null in layout");
                }
                C20T c20t = c20f.A04;
                try {
                    threadLocal.set(c49602Gl);
                    if (c20t.A03) {
                        C20U c20u = c20t.A02;
                        C20H c20h2 = (C20H) c20u.A00();
                        c20u.A01(c20h);
                        if (c20h2 != null && AnonymousClass050.defaultInstance.A0Q) {
                            AbstractC82113rT.A00(C1HA.A02, "StateProvider:recursiveScope", C75023cM.A00, c20t.A00);
                        }
                        try {
                            C2H3 c2h3A00 = AbstractC49612Gm.A00(context, c49602Gl, c29g, j);
                            Point point = c49602Gl.A00;
                            int i4 = point.x;
                            int i5 = point.y;
                            C2JM c2jm = c2g5.A06;
                            if (c2jm != null) {
                                arrayList = new ArrayList(c2jm.A01);
                                C2GX c2gx2 = c2jm.A00;
                                c2gx = new C2GX();
                                c2gx.A01(c2gx2);
                            } else {
                                arrayList = null;
                            }
                            C2HA c2ha = new C2HA(c41681s6, c2hb, c2gx, c2h3A00, arrayList, i4, i5, j);
                            if (c2h3A00 != null) {
                                try {
                                    AbstractC49612Gm.A02(c41681s6, c49602Gl, c2h3A00, c2ha);
                                } catch (Exception e) {
                                    throw C82753sd.A00(c41681s6, e);
                                }
                            }
                            c2hbA02 = C49862Hn.A02(c49602Gl, c2ha, c2g5, c20h, c49592Gk, i, i2);
                            if (c2h3A00 != null) {
                                c2h3A00.A04();
                            }
                            C20H c20h3 = (C20H) c20u.A00();
                            c20u.A01(c20h2);
                            if (c20h3 != c20h) {
                                throw AnonymousClass001.A0P("Check failed.");
                            }
                            threadLocal.set(c4d3);
                            c49602Gl.A05 = null;
                            c49602Gl.A04 = null;
                            c49602Gl.A03 = null;
                            c49602Gl.A01 = null;
                            c49602Gl.A06 = true;
                            AbstractC45231yj.A01.addAndGet(1L);
                            if (AbstractC42311tU.A01()) {
                                AbstractC45231yj.A02.addAndGet(1L);
                            }
                        } catch (Throwable th2) {
                            C20H c20h4 = (C20H) c20u.A00();
                            c20u.A01(c20h2);
                            if (c20h4 != c20h) {
                                throw AnonymousClass001.A0P("Check failed.");
                            }
                            throw th2;
                        }
                    } else {
                        C2H3 c2h3A002 = AbstractC49612Gm.A00(context, c49602Gl, c29g, j);
                        Point point2 = c49602Gl.A00;
                        int i6 = point2.x;
                        int i7 = point2.y;
                        C2JM c2jm2 = c2g5.A06;
                        if (c2jm2 != null) {
                            arrayList2 = new ArrayList(c2jm2.A01);
                            C2GX c2gx3 = c2jm2.A00;
                            c2gx = new C2GX();
                            c2gx.A01(c2gx3);
                        } else {
                            arrayList2 = null;
                        }
                        C2HA c2ha2 = new C2HA(c41681s6, c2hb, c2gx, c2h3A002, arrayList2, i6, i7, j);
                        if (c2h3A002 != null) {
                            try {
                                AbstractC49612Gm.A02(c41681s6, c49602Gl, c2h3A002, c2ha2);
                            } catch (Exception e2) {
                                throw C82753sd.A00(c41681s6, e2);
                            }
                        }
                        c2hbA02 = C49862Hn.A02(c49602Gl, c2ha2, c2g5, c20h, c49592Gk, i, i2);
                        if (c2h3A002 != null) {
                            c2h3A002.A04();
                        }
                        threadLocal.set(c4d3);
                        c49602Gl.A05 = null;
                        c49602Gl.A04 = null;
                        c49602Gl.A03 = null;
                        c49602Gl.A01 = null;
                        c49602Gl.A06 = true;
                        AbstractC45231yj.A01.addAndGet(1L);
                        if (AbstractC42311tU.A01()) {
                            AbstractC45231yj.A02.addAndGet(1L);
                        }
                    }
                } catch (Throwable th3) {
                    threadLocal.set(c4d3);
                    c49602Gl.A05 = null;
                    c49602Gl.A04 = null;
                    c49602Gl.A03 = null;
                    c49602Gl.A01 = null;
                    c49602Gl.A06 = true;
                    AbstractC45231yj.A01.addAndGet(1L);
                    if (!AbstractC42311tU.A01()) {
                        throw th3;
                    }
                    AbstractC45231yj.A02.addAndGet(1L);
                    throw th3;
                }
            }
            c20k.A00(c20i);
            if (zBc3) {
                ComponentsSystrace.A00();
            }
            return c2hbA02;
        } catch (Throwable th4) {
            C20I c20i2 = c20h.A03;
            c20i2.A00.A00(c20i2);
            if (zBc3) {
                ComponentsSystrace.A00();
            }
            throw th4;
        }
    }
}
