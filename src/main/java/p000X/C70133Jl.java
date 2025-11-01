package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* renamed from: X.3Jl */
/* loaded from: classes2.dex */
public final class C70133Jl {
    public final C273418w A00 = C273518x.A00(131136);
    public final C273418w A02 = C273518x.A00(65727);
    public final C273418w A01 = C273518x.A00(131160);

    /* JADX WARN: Removed duplicated region for block: B:121:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Bundle A00(Context context, Bundle bundle) {
        int i;
        File fileA0G;
        Parcel parcelObtain;
        byte[] bArr;
        C02M.A05("BigBundle.onCreateRestore", 1917384062);
        if (context == null || bundle == null) {
            i = 1333119293;
        } else {
            try {
                if (bundle.get("_bigbundle_length_") != null && bundle.get("_bigbundle_path_") != null) {
                    int i2 = bundle.getInt("_bigbundle_length_");
                    try {
                        fileA0G = AnonymousClass001.A0G(bundle.getString("_bigbundle_path_"));
                    } catch (IOException e) {
                        C273418w.A06(this.A02).softReport("BigBundle", "onCreateRestore", e);
                        bundle = null;
                    }
                    if (!fileA0G.exists()) {
                        C18960nH.A0F("BigBundle", "BigBundle file missing");
                        C273418w.A06(this.A02).DBI("BigBundle", AbstractC10760Rg.A0Z("File missing: ", fileA0G.getName()));
                        C02M.A00(863285433);
                        return null;
                    }
                    try {
                        try {
                            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(fileA0G));
                            try {
                                try {
                                    DataInputStream dataInputStream = new DataInputStream(bufferedInputStream);
                                    try {
                                        bArr = new byte[i2];
                                        dataInputStream.readFully(bArr);
                                        parcelObtain = Parcel.obtain();
                                    } catch (Throwable th) {
                                        th = th;
                                        parcelObtain = null;
                                    }
                                    try {
                                        parcelObtain.unmarshall(bArr, 0, i2);
                                        parcelObtain.setDataPosition(0);
                                        Bundle bundle2 = new Bundle(C18O.A0Q(context));
                                        bundle2.readFromParcel(parcelObtain);
                                        bundle.remove("_bigbundle_length_");
                                        bundle.remove("_bigbundle_path_");
                                        bundle.putAll(bundle2);
                                        dataInputStream.close();
                                        bufferedInputStream.close();
                                        parcelObtain.recycle();
                                        fileA0G.delete();
                                        i = 419092384;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        try {
                                            throw th;
                                        } catch (Throwable th3) {
                                            C0GM.A00(dataInputStream, th);
                                            throw th3;
                                        }
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    parcelObtain = null;
                                    try {
                                        throw th;
                                    } catch (Throwable th5) {
                                        C0GM.A00(bufferedInputStream, th);
                                        throw th5;
                                    }
                                }
                            } catch (Throwable th6) {
                                th = th6;
                                throw th;
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            fileA0G.delete();
                            throw th;
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        if (parcelObtain != null) {
                            parcelObtain.recycle();
                        }
                        fileA0G.delete();
                        throw th;
                    }
                }
            } catch (Throwable th9) {
                C02M.A00(1095723095);
                throw th9;
            }
        }
        C02M.A00(i);
        return bundle;
    }

    public final void A01(Context context, Bundle bundle, String str) {
        if (context != null) {
            C1BN.A0A();
            InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
            if (C18N.A1X(interfaceC90164IoA08, 36312024342532498L)) {
                Parcel parcelObtain = Parcel.obtain();
                C24750yX.A0C(parcelObtain);
                try {
                    try {
                        bundle.writeToParcel(parcelObtain, 0);
                        if (parcelObtain.dataSize() > C1Vd.A00(AbstractC69223Ev.A00, interfaceC90164IoA08, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE)) {
                            byte[] bArrMarshall = parcelObtain.marshall();
                            InterfaceC884049y interfaceC884049y = (InterfaceC884049y) C273418w.A0D(this.A00);
                            C2OQ c2oq = new C2OQ();
                            c2oq.A02("__subdir__", str);
                            c2oq.A01 = context.getDir(AbstractC10760Rg.A0Z("bigbundle_", str), 0);
                            File fileAZT = interfaceC884049y.AZT(new C2OR(c2oq), 216637974);
                            fileAZT.mkdir();
                            File[] fileArrListFiles = fileAZT.listFiles();
                            if (fileArrListFiles != null) {
                                C09U c09u = new C09U(fileArrListFiles);
                                while (c09u.hasNext()) {
                                    File file = (File) c09u.next();
                                    if (file.lastModified() < C273418w.A00(this.A01) - TimeUnit.HOURS.toMillis(12L)) {
                                        file.delete();
                                    }
                                }
                            }
                            File fileCreateTempFile = File.createTempFile("bundle", "", fileAZT);
                            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
                            try {
                                fileOutputStream.write(bArrMarshall);
                                fileOutputStream.close();
                                bundle.clear();
                                bundle.putInt("_bigbundle_length_", bArrMarshall.length);
                                bundle.putString("_bigbundle_path_", fileCreateTempFile.getPath());
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    C0GM.A00(fileOutputStream, th);
                                    throw th2;
                                }
                            }
                        }
                    } catch (IOException e) {
                        C18960nH.A0I("BigBundle", "Could not save to file", e);
                        C273418w.A06(this.A02).softReport("BigBundle", "onSaveInstanceStateShrink", e);
                    }
                } finally {
                    parcelObtain.recycle();
                }
            }
        }
    }
}
