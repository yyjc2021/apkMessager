package p000X;

import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.google.common.base.Charsets;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.1Ic, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class RunnableC29211Ic implements Runnable {
    public static final String __redex_internal_original_name = "QPLConfigManager$1";
    public final /* synthetic */ C29201Ib A00;

    public RunnableC29211Ic(C29201Ib c29201Ib) {
        this.A00 = c29201Ib;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0105 A[Catch: all -> 0x01e1, TryCatch #0 {all -> 0x01e1, blocks: (B:8:0x0039, B:10:0x0040, B:12:0x0047, B:13:0x0058, B:15:0x0062, B:17:0x0068, B:19:0x006e, B:21:0x0074, B:30:0x009b, B:32:0x00a1, B:34:0x00a7, B:37:0x00b9, B:39:0x00bf, B:42:0x00d2, B:44:0x00d8, B:46:0x00de, B:84:0x01b6, B:47:0x00e6, B:40:0x00ce, B:48:0x00f6, B:35:0x00b5, B:50:0x00fd, B:52:0x0105, B:56:0x0112, B:58:0x0118, B:59:0x011f, B:61:0x012b, B:64:0x013c, B:66:0x0142, B:72:0x015c, B:78:0x0172, B:75:0x0164, B:77:0x0169, B:69:0x014e, B:71:0x0153, B:79:0x018b, B:80:0x0195, B:62:0x0131, B:55:0x010c, B:81:0x01a7, B:24:0x007c, B:26:0x0086, B:28:0x0090, B:83:0x01b0), top: B:121:0x0039 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01a7 A[Catch: all -> 0x01e1, TryCatch #0 {all -> 0x01e1, blocks: (B:8:0x0039, B:10:0x0040, B:12:0x0047, B:13:0x0058, B:15:0x0062, B:17:0x0068, B:19:0x006e, B:21:0x0074, B:30:0x009b, B:32:0x00a1, B:34:0x00a7, B:37:0x00b9, B:39:0x00bf, B:42:0x00d2, B:44:0x00d8, B:46:0x00de, B:84:0x01b6, B:47:0x00e6, B:40:0x00ce, B:48:0x00f6, B:35:0x00b5, B:50:0x00fd, B:52:0x0105, B:56:0x0112, B:58:0x0118, B:59:0x011f, B:61:0x012b, B:64:0x013c, B:66:0x0142, B:72:0x015c, B:78:0x0172, B:75:0x0164, B:77:0x0169, B:69:0x014e, B:71:0x0153, B:79:0x018b, B:80:0x0195, B:62:0x0131, B:55:0x010c, B:81:0x01a7, B:24:0x007c, B:26:0x0086, B:28:0x0090, B:83:0x01b0), top: B:121:0x0039 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        boolean z;
        C4D9 c4d9;
        InterfaceC88944Cu interfaceC88944Cu;
        AtomicReference atomicReference;
        C1FT c1ft;
        String string;
        ObjectInputStream objectInputStreamA00;
        C1JH c1jhA00;
        C45D c1jr;
        C1JW c1jw;
        int i;
        C1LT c1lt;
        String[] strArr;
        String[] strArr2;
        C29201Ib c29201Ib = this.A00;
        AwakeTimeSinceBootClock awakeTimeSinceBootClock = c29201Ib.A00;
        long jNowNanos = awakeTimeSinceBootClock.nowNanos();
        boolean z2 = true;
        int i2 = 0;
        try {
            atomicReference = c29201Ib.A04;
            C1J3 c1j3 = (C1J3) c29201Ib.A05.get();
            String strA00 = c29201Ib.A02.A00();
            c1ft = c29201Ib.A03;
            string = strA00 == null ? null : C1J8.A00.A01(strA00, Charsets.UTF_8).toString();
            try {
                objectInputStreamA00 = c1j3.A00(string);
            } catch (IOException e) {
                C18960nH.A0I("QPLConfig", AbstractC76793hO.A00(462), e);
            }
        } catch (Exception e2) {
            e = e2;
            z = false;
        }
        try {
            C1JU c1ju = null;
            c1ju = null;
            c1lz = null;
            C1LZ c1lz = null;
            c1ju = null;
            c1ju = null;
            c1ju = null;
            c1ju = null;
            c1ju = null;
            c1ju = null;
            c1ju = null;
            c1ju = null;
            if (atomicReference.get() == null) {
                int i3 = objectInputStreamA00.readInt();
                if (i3 != 7) {
                    C18960nH.A0N("QPLConfig", "unsupported config version %d", Integer.valueOf(i3));
                } else {
                    String utf = objectInputStreamA00.readUTF();
                    if (atomicReference.get() == null && (c1jhA00 = C1JH.A00(objectInputStreamA00, atomicReference)) != null && atomicReference.get() == null) {
                        byte b = objectInputStreamA00.readByte();
                        if (b == 1) {
                            c1jr = AnonymousClass354.A00(objectInputStreamA00, atomicReference);
                        } else if (b == 2) {
                            long j = objectInputStreamA00.readLong();
                            if (atomicReference.get() == null) {
                                C1HX c1hxA00 = C1JR.A00(objectInputStreamA00);
                                if (atomicReference.get() == null) {
                                    c1jr = new C1JR(c1hxA00, C1JR.A00(objectInputStreamA00), j);
                                }
                            }
                        } else if (b != 0) {
                            throw C18O.A0V("We do not support metadata type ", b);
                        }
                        if (c1jr != null && atomicReference.get() == null) {
                            int i4 = objectInputStreamA00.readInt();
                            if (i4 != 0) {
                                c1jw = new C1JW();
                                c1jw.A00 = new C1LP();
                                for (int i5 = 0; i5 < i4; i5++) {
                                    if (atomicReference.get() == null) {
                                        int i6 = objectInputStreamA00.readInt();
                                        C1LS c1ls = new C1LS();
                                        int i7 = objectInputStreamA00.readInt();
                                        for (int i8 = 0; i8 < i7; i8++) {
                                            if (atomicReference.get() == null) {
                                                c1ls.put(objectInputStreamA00.readUTF(), Integer.valueOf(objectInputStreamA00.readInt()));
                                            } else if (atomicReference.get() == null) {
                                                throw AnonymousClass001.A0P("StringToIntMap.load should return null only on interruption");
                                            }
                                        }
                                        c1jw.A00.put(i6, c1ls);
                                    }
                                    c1jw = null;
                                    break;
                                }
                                i = objectInputStreamA00.readInt();
                                if (i <= 1024) {
                                    throw AnonymousClass001.A0H("Data is corruped: size is exceeding the limit");
                                }
                                int[] iArr = new int[i];
                                int i9 = 0;
                                int i10 = 0;
                                while (true) {
                                    if (i10 >= i) {
                                        c1lt = new C1LT(iArr);
                                        break;
                                    } else if (atomicReference.get() != null) {
                                        c1lt = new C1LT(new int[0]);
                                        break;
                                    } else {
                                        iArr[i10] = objectInputStreamA00.readInt();
                                        i10++;
                                    }
                                }
                                C24750yX.A0G(c1ft, 2);
                                short s = objectInputStreamA00.readShort();
                                if (s != 0) {
                                    C1LP c1lp = new C1LP();
                                    while (true) {
                                        if (i9 >= s) {
                                            c1lp.A00 = true;
                                            c1lp.size();
                                            c1lz = new C1LZ(c1lp);
                                            break;
                                        }
                                        if (atomicReference.get() != null) {
                                            break;
                                        }
                                        int i11 = objectInputStreamA00.readInt();
                                        int i12 = objectInputStreamA00.readShort();
                                        if (i12 == 0) {
                                            strArr = null;
                                        } else {
                                            strArr = new String[i12];
                                            for (int i13 = 0; i13 < i12; i13++) {
                                                strArr[i13] = objectInputStreamA00.readUTF();
                                            }
                                        }
                                        int i14 = objectInputStreamA00.readShort();
                                        if (i14 == 0) {
                                            strArr2 = null;
                                        } else {
                                            strArr2 = new String[i14];
                                            for (int i15 = 0; i15 < i14; i15++) {
                                                strArr2[i15] = objectInputStreamA00.readUTF();
                                            }
                                        }
                                        C1LU c1lu = new C1LU();
                                        c1lu.A00 = C1LV.A00(strArr);
                                        c1lu.A01 = C1LV.A00(strArr2);
                                        c1lp.put(i11, c1lu);
                                        i9++;
                                    }
                                }
                                c1ju = new C1JU(c1lt, c1jr, c1jhA00, c1jw, c1lz, string, utf);
                            } else {
                                c1jw = null;
                                i = objectInputStreamA00.readInt();
                                if (i <= 1024) {
                                }
                            }
                            long jNowNanos2 = awakeTimeSinceBootClock.nowNanos() - jNowNanos;
                            c4d9 = c29201Ib.A0G;
                            if (c4d9 != null) {
                                c4d9.AHP(jNowNanos2, i2, z2);
                            }
                            interfaceC88944Cu = c29201Ib.A0H;
                            if (interfaceC88944Cu != null) {
                                interfaceC88944Cu.Bwx();
                            }
                            if (!z2) {
                                jNowNanos2 = -jNowNanos2;
                            }
                            c29201Ib.A0E = jNowNanos2;
                            c29201Ib.A0C = i2;
                        }
                    }
                }
            }
            objectInputStreamA00.close();
            if (c1ju != null) {
                C1GT.A00(atomicReference, null, c1ju);
                try {
                    C1JH c1jh = c1ju.A02;
                    InterfaceC76473fO interfaceC76473fO = c1jh.A03;
                    int size = interfaceC76473fO != null ? interfaceC76473fO.size() + 1 : 1;
                    InterfaceC76473fO interfaceC76473fO2 = c1jh.A02;
                    if (interfaceC76473fO2 != null) {
                        size += interfaceC76473fO2.size();
                    }
                    C45D c45d = c1ju.A01;
                    if (c45d != null) {
                        size += c45d.A02();
                    }
                    i2 = size;
                } catch (Exception e3) {
                    e = e3;
                    z = true;
                    ((C0NH) c29201Ib.A06.get()).DBJ("QPLConfig", String.format("Failed to load config: %s", e.getMessage()), 1);
                    z2 = z;
                    long jNowNanos22 = awakeTimeSinceBootClock.nowNanos() - jNowNanos;
                    c4d9 = c29201Ib.A0G;
                    if (c4d9 != null) {
                    }
                    interfaceC88944Cu = c29201Ib.A0H;
                    if (interfaceC88944Cu != null) {
                    }
                    if (!z2) {
                    }
                    c29201Ib.A0E = jNowNanos22;
                    c29201Ib.A0C = i2;
                }
            } else {
                z2 = false;
            }
            long jNowNanos222 = awakeTimeSinceBootClock.nowNanos() - jNowNanos;
            c4d9 = c29201Ib.A0G;
            if (c4d9 != null) {
            }
            interfaceC88944Cu = c29201Ib.A0H;
            if (interfaceC88944Cu != null) {
            }
            if (!z2) {
            }
            c29201Ib.A0E = jNowNanos222;
            c29201Ib.A0C = i2;
        } catch (Throwable th) {
            try {
                objectInputStreamA00.close();
            } catch (Throwable th2) {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
            }
            throw th;
        }
    }
}
