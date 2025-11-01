package p000X;

import android.util.LruCache;
import java.util.AbstractMap;
import java.util.Locale;

/* renamed from: X.5do */
/* loaded from: classes4.dex */
public final class C116525do {
    public long A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public C52460Pnk[] A06;
    public static final String A09 = AbstractC10760Rg.A0k("ABCDEFGHIJKLMNOPQRSTUVWXYZ", "ABCDEFGHIJKLMNOPQRSTUVWXYZ".toLowerCase(Locale.ROOT), "0123456789");
    public static final C116535dp A08 = new C116535dp();
    public static final AbstractMap.SimpleEntry[] A0A = {new AbstractMap.SimpleEntry("x-fb-fna-hit", "fna"), new AbstractMap.SimpleEntry("x-fb-edge-hit", "edge"), new AbstractMap.SimpleEntry("x-fb-origin-hit", "origin")};
    public static final LruCache A07 = new LruCache(50);
}
