package p000X;

import android.content.Context;
import android.os.Handler;
import java.io.File;
import java.io.IOException;

/* renamed from: X.041, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass041 {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public Context A04;
    public Handler A05;
    public AbstractC09290Jw A06;
    public C060003y A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;

    public String A00() {
        try {
            return new File(AbstractC14970eT.A00(this.A04, 194178138), this.A0A.replace('.', '_').replace(':', '_')).getCanonicalPath();
        } catch (IOException e) {
            AbstractC23000uN.A00().C3q("SigquitTimeFilePath", e, null);
            return null;
        }
    }
}
