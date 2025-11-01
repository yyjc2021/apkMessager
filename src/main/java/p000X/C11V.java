package p000X;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Parcel;
import android.os.StrictMode;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.11V, reason: invalid class name */
/* loaded from: classes.dex */
public final class C11V extends AbstractC258612w implements C15E {
    public boolean A00;
    public final ArrayList A01;

    @Override // p000X.AnonymousClass144, p000X.C15G
    public int A04(StrictMode.ThreadPolicy threadPolicy, String str, int i) {
        if (this.A00) {
            return super.A04(threadPolicy, str, i);
        }
        return 0;
    }

    @Override // p000X.AnonymousClass144, p000X.C15G
    public String A06() {
        return "BackupSoSource";
    }

    @Override // p000X.AbstractC258612w, p000X.C15G
    public void A08(int i) throws IOException {
        if ((i & 8) == 0) {
            super.A08(i);
            this.A00 = true;
        }
    }

    @Override // p000X.AbstractC258612w
    public AbstractC263114q A0A() {
        return new C262914o(this);
    }

    @Override // p000X.AbstractC258612w
    public C24190xA[] A0D() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C23800vx c23800vx = (C23800vx) this.A01.get(0);
        C23880wW c23880wW = new C23880wW(c23800vx, c23800vx);
        try {
            C24190xA[] c24190xAArrA01 = c23880wW.A01();
            c23880wW.close();
            return c24190xAArrA01;
        } catch (Throwable th) {
            try {
                c23880wW.close();
                throw th;
            } catch (Throwable th2) {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                throw th;
            }
        }
    }

    @Override // p000X.C15E
    public C15G Clc(ApplicationInfo applicationInfo) {
        C11V c11v = new C11V(((AbstractC258612w) this).A01, applicationInfo, ((AnonymousClass144) this).A01.getName(), true);
        try {
            c11v.A08(0);
            return c11v;
        } catch (IOException e) {
            throw AnonymousClass001.A0U(e);
        }
    }

    public C11V(Context context, ApplicationInfo applicationInfo, String str, boolean z) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        super(context, str, z);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        this.A01 = arrayListA0t;
        this.A00 = false;
        arrayListA0t.add(new C23800vx(context, AnonymousClass001.A0G(applicationInfo.sourceDir), str, "^lib/([^/]+)/([^/]+\\.so)$"));
        String[] strArr = applicationInfo.splitSourceDirs;
        if (strArr != null) {
            try {
                for (String str2 : strArr) {
                    C23800vx c23800vx = new C23800vx(context, AnonymousClass001.A0G(str2), str, "^lib/([^/]+)/([^/]+\\.so)$");
                    C23880wW c23880wW = new C23880wW(c23800vx, c23800vx);
                    try {
                        boolean zA1N = AnonymousClass001.A1N(c23880wW.A02().length);
                        c23880wW.close();
                        if (zA1N) {
                            AbstractC10760Rg.A1F("adding backup source from split: ", c23800vx.toString(), "BackupSoSource");
                            this.A01.add(c23800vx);
                        }
                    } catch (Throwable th) {
                        try {
                            c23880wW.close();
                        } catch (Throwable th2) {
                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                        }
                        throw th;
                    }
                }
            } catch (IOException e) {
                Log.w("BackupSoSource", "failed to read split apks", e);
            }
        }
    }

    @Override // p000X.AbstractC258612w
    public byte[] A0C() {
        byte[] bArrMarshall;
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeByte((byte) 3);
            Context context = ((AbstractC258612w) this).A01;
            PackageManager packageManager = context.getPackageManager();
            int i = 0;
            if (packageManager != null) {
                try {
                    i = packageManager.getPackageInfo(context.getPackageName(), 0).versionCode;
                } catch (PackageManager.NameNotFoundException | RuntimeException unused) {
                }
            }
            parcelObtain.writeInt(i);
            ArrayList arrayList = this.A01;
            parcelObtain.writeInt(arrayList.size());
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                parcelObtain.writeByteArray(((C23800vx) it.next()).A0C());
            }
            String str = context.getApplicationInfo().sourceDir;
            if (str == null) {
                parcelObtain.writeByte((byte) 1);
                bArrMarshall = parcelObtain.marshall();
            } else {
                File canonicalFile = AnonymousClass001.A0G(str).getCanonicalFile();
                if (canonicalFile.exists()) {
                    parcelObtain.writeByte((byte) 2);
                    parcelObtain.writeString(canonicalFile.getPath());
                    parcelObtain.writeLong(canonicalFile.lastModified());
                    bArrMarshall = parcelObtain.marshall();
                } else {
                    parcelObtain.writeByte((byte) 1);
                    bArrMarshall = parcelObtain.marshall();
                }
            }
            return bArrMarshall;
        } finally {
            parcelObtain.recycle();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.io.File] */
    @Override // p000X.AnonymousClass144, p000X.C15G
    public String toString() throws IOException {
        String name;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("BackupSoSource");
        sbA0k.append("[root = ");
        ?? canonicalPath = ((AnonymousClass144) this).A01;
        try {
            canonicalPath = canonicalPath.getCanonicalPath();
            name = canonicalPath;
        } catch (IOException unused) {
            name = canonicalPath.getName();
        }
        sbA0k.append(name);
        sbA0k.append(" flags = ");
        sbA0k.append(((AnonymousClass144) this).A00);
        sbA0k.append(" apks = ");
        AnonymousClass001.A1H(sbA0k, this.A01);
        return AnonymousClass001.A0e("]", sbA0k);
    }
}
