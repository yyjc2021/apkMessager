package p000X;

/* renamed from: X.06m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C065206m {
    public C065206m() {
        final C06o c06o = AbstractC065306n.A00;
        if (c06o.A02.getAndSet(true)) {
            return;
        }
        c06o.A00.close();
        c06o.A01.execute(new Runnable() { // from class: X.06p
            public static final String __redex_internal_original_name = "FsStats$FsStatsReporter$availableDiskSpaceKbAsync$1";

            @Override // java.lang.Runnable
            public final void run() {
                C06o c06o2 = c06o;
                c06o2.A03.set(C05E.A01().A07(C0RG.A00) >> 10);
                c06o2.A00.open();
                c06o2.A02.set(false);
            }
        });
    }
}
