package p000X;

/* renamed from: X.0P2 */
/* loaded from: classes.dex */
public final class C0P2 extends AbstractC14600ds {
    public C0SJ appWakeups = new C0SJ(0);

    public static C0P3 A00(C0P2 c0p2, C0P2 c0p22, Object obj, int i) {
        C0SJ c0sj = c0p2.appWakeups;
        Object objA06 = c0p22.appWakeups.A06(i);
        AnonymousClass066.A00(objA06);
        Integer num = ((C0P3) objA06).A02;
        C0P3 c0p3 = new C0P3();
        c0p3.A02 = num;
        c0p3.A00 = 0L;
        c0p3.A01 = 0L;
        c0sj.put(obj, c0p3);
        return (C0P3) c0p22.appWakeups.A06(i);
    }

    @Override // p000X.AbstractC14600ds
    public /* bridge */ /* synthetic */ AbstractC14600ds A08(AbstractC14600ds abstractC14600ds, AbstractC14600ds abstractC14600ds2) {
        C0P2 c0p2 = (C0P2) abstractC14600ds;
        C0P2 c0p22 = (C0P2) abstractC14600ds2;
        if (c0p22 == null) {
            c0p22 = new C0P2();
        }
        C0SJ c0sj = c0p22.appWakeups;
        if (c0p2 != null) {
            c0sj.clear();
            int i = 0;
            while (true) {
                C0SJ c0sj2 = this.appWakeups;
                if (i >= c0sj2.size()) {
                    break;
                }
                Object objA04 = c0sj2.A04(i);
                C0P3 c0p3A00 = A00(c0p22, this, objA04, i);
                C0P3 c0p3 = (C0P3) c0p2.appWakeups.get(objA04);
                C0P3 c0p32 = (C0P3) c0p22.appWakeups.get(objA04);
                if (c0p3 == null) {
                    c0p32.A00(c0p3A00);
                } else {
                    if (c0p3.A02 != c0p3A00.A02) {
                        AbstractC09940Nm.A00("AppWakeupMetrics", AbstractC10760Rg.A0L(c0p3, "Diff only allowed for similar kind of wakeups: ", c0p3A00.toString(), ", "), null);
                    }
                    c0p32.A02 = c0p3A00.A02;
                    c0p32.A00 = c0p3A00.A00 - c0p3.A00;
                    c0p32.A01 = c0p3A00.A01 - c0p3.A01;
                }
                i++;
            }
        } else {
            c0sj.clear();
            c0sj.A09(this.appWakeups);
        }
        return c0p22;
    }

    @Override // p000X.AbstractC14600ds
    public /* bridge */ /* synthetic */ AbstractC14600ds A09(AbstractC14600ds abstractC14600ds, AbstractC14600ds abstractC14600ds2) {
        C0P2 c0p2 = (C0P2) abstractC14600ds;
        C0P2 c0p22 = (C0P2) abstractC14600ds2;
        if (c0p22 == null) {
            c0p22 = new C0P2();
        }
        C0SJ c0sj = c0p22.appWakeups;
        if (c0p2 != null) {
            c0sj.clear();
            int i = 0;
            int i2 = 0;
            while (true) {
                C0SJ c0sj2 = this.appWakeups;
                if (i2 >= c0sj2.size()) {
                    break;
                }
                Object objA04 = c0sj2.A04(i2);
                A00(c0p22, this, objA04, i2).A01((C0P3) c0p2.appWakeups.get(objA04), (C0P3) c0p22.appWakeups.get(objA04));
                i2++;
            }
            while (true) {
                C0SJ c0sj3 = c0p2.appWakeups;
                if (i >= c0sj3.size()) {
                    break;
                }
                Object objA042 = c0sj3.A04(i);
                if (!c0p22.appWakeups.containsKey(objA042)) {
                    c0p22.appWakeups.put(objA042, c0p2.appWakeups.A06(i));
                }
                i++;
            }
        } else {
            c0sj.clear();
            c0sj.A09(this.appWakeups);
        }
        return c0p22;
    }

    @Override // p000X.AbstractC14600ds
    public /* bridge */ /* synthetic */ void A0A(AbstractC14600ds abstractC14600ds) {
        C0SJ c0sj = this.appWakeups;
        c0sj.clear();
        c0sj.A09(((C0P2) abstractC14600ds).appWakeups);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return AbstractC14690e1.A02(this.appWakeups, ((C0P2) obj).appWakeups);
    }

    public int hashCode() {
        C0SJ c0sj = this.appWakeups;
        if (c0sj != null) {
            return c0sj.hashCode();
        }
        return 0;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        int i = 0;
        while (true) {
            C0SJ c0sj = this.appWakeups;
            if (i >= c0sj.size()) {
                return sbA0k.toString();
            }
            sbA0k.append((String) c0sj.A04(i));
            sbA0k.append(": ");
            sbA0k.append(this.appWakeups.A06(i));
            AnonymousClass001.A1G(sbA0k);
            i++;
        }
    }
}
