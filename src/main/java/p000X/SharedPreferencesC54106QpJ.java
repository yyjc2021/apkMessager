package p000X;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.google.crypto.tink.BinaryKeysetReader;
import com.google.crypto.tink.daead.DeterministicAeadConfig;
import java.io.ByteArrayInputStream;
import java.io.CharConversionException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.KeyStoreException;
import java.security.ProviderException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import redex.C$StoreFenceHelper;

/* renamed from: X.QpJ */
/* loaded from: classes10.dex */
public final class SharedPreferencesC54106QpJ implements SharedPreferences {
    public SharedPreferences A00;
    public InterfaceC55833RqY A01;
    public InterfaceC55834RqZ A02;
    public String A03;
    public CopyOnWriteArrayList A04;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:354:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:414:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:486:0x00cd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:507:0x0193 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:521:0x026a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:530:0x03cb A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12, types: [X.O5C] */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static SharedPreferencesC54106QpJ A00(Context context, C46921MWk c46921MWk, String str) throws GeneralSecurityException, CharConversionException {
        C52846PuQ c52846PuQA03;
        O5C o5cA01;
        PQH pqh;
        List listA01;
        QQY qqy;
        C52846PuQ c52846PuQA032;
        PQH pqh2;
        List listA012;
        ByteBuffer byteBufferAllocate;
        byte[] bArrA01;
        C51967PQc c51967PQc;
        Collection collection;
        ByteBuffer byteBufferAllocate2;
        byte[] bArrA012;
        C51967PQc c51967PQc2;
        Collection collection2;
        boolean zA00;
        InterfaceC55833RqY interfaceC55833RqY;
        boolean zA002;
        String str2 = c46921MWk.A01;
        DeterministicAeadConfig.A00();
        QVJ.A00();
        Context applicationContext = context.getApplicationContext();
        Throwable e = null;
        o5cA01 = null;
        O5C o5cA012 = null;
        C52409Pmq c52409PmqA01 = A01("AES256_SIV");
        if (applicationContext == null) {
            throw AnonymousClass001.A0L("need an Android context");
        }
        String strA0Z = AbstractC10760Rg.A0Z("android-keystore://", str2);
        if (!strA0Z.startsWith("android-keystore://")) {
            throw AnonymousClass001.A0L("key URI must start with android-keystore://");
        }
        Object obj = AbstractC53645QUp.A00;
        synchronized (obj) {
            try {
                try {
                    String string = applicationContext.getApplicationContext().getSharedPreferences(str, 0).getString("__androidx_security_crypto_encrypted_prefs_key_keyset__", null);
                    if (string == null) {
                        String strA01 = "cannot use Android Keystore, it'll be disabled";
                        NL7 nl7 = new NL7();
                        try {
                            zA002 = NL7.A00(strA0Z);
                        } catch (GeneralSecurityException | ProviderException e2) {
                            e = e2;
                        }
                        try {
                            strA01 = nl7.A01(strA0Z);
                            interfaceC55833RqY = strA01;
                        } catch (GeneralSecurityException | ProviderException e3) {
                            e = e3;
                            if (!zA002) {
                                throw new KeyStoreException(String.format("the master key %s exists but is unusable", strA0Z), e);
                            }
                            Log.w("AndroidKeysetManager", strA01, e);
                            interfaceC55833RqY = null;
                            c52846PuQA03 = A02(AbstractC54628REk.A0C(PQH.DEFAULT_INSTANCE));
                            c52846PuQA03.A02(c52409PmqA01);
                            c52846PuQA03.A01(((PQZ) AbstractC53823Qgm.A00(c52846PuQA03.A00().A01).keyInfo_.get(0)).keyId_);
                            AbstractC53645QUp.A00(interfaceC55833RqY, c52846PuQA03.A00(), new C53449QHv(applicationContext, "__androidx_security_crypto_encrypted_prefs_key_keyset__", str));
                            new C53449QHv(applicationContext, "__androidx_security_crypto_encrypted_prefs_key_keyset__", str);
                            synchronized (c52846PuQA03) {
                            }
                        }
                        c52846PuQA03 = A02(AbstractC54628REk.A0C(PQH.DEFAULT_INSTANCE));
                        c52846PuQA03.A02(c52409PmqA01);
                        c52846PuQA03.A01(((PQZ) AbstractC53823Qgm.A00(c52846PuQA03.A00().A01).keyInfo_.get(0)).keyId_);
                        AbstractC53645QUp.A00(interfaceC55833RqY, c52846PuQA03.A00(), new C53449QHv(applicationContext, "__androidx_security_crypto_encrypted_prefs_key_keyset__", str));
                    } else {
                        try {
                            byte[] bArrA013 = AbstractC53617QTc.A01(string);
                            try {
                                o5cA01 = new NL7().A01(strA0Z);
                            } catch (GeneralSecurityException | ProviderException e4) {
                                e = e4;
                                c52846PuQA03 = A03(bArrA013);
                                Log.w("AndroidKeysetManager", "cannot use Android Keystore, it'll be disabled", e);
                            }
                            try {
                                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrA013);
                                BinaryKeysetReader binaryKeysetReader = new BinaryKeysetReader();
                                binaryKeysetReader.A00 = byteArrayInputStream;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                PQH pqh3 = C53890Qi6.A00(o5cA01, binaryKeysetReader).A01;
                                PPJ ppjA0C = AbstractC54628REk.A0C(pqh3);
                                ppjA0C.A06(pqh3);
                                c52846PuQA03 = A02(ppjA0C);
                            } catch (IOException | GeneralSecurityException e5) {
                                e = e5;
                                c52846PuQA03 = A03(bArrA013);
                                new C53449QHv(applicationContext, "__androidx_security_crypto_encrypted_prefs_key_keyset__", str);
                                synchronized (c52846PuQA03) {
                                }
                            }
                        } catch (IOException unused) {
                            throw e;
                        }
                    }
                    new C53449QHv(applicationContext, "__androidx_security_crypto_encrypted_prefs_key_keyset__", str);
                } catch (ClassCastException | IllegalArgumentException unused2) {
                    throw new CharConversionException(String.format("can't read keyset; the pref value %s is not a valid hex string", "__androidx_security_crypto_encrypted_prefs_key_keyset__"));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (c52846PuQA03) {
            try {
                pqh = (PQH) c52846PuQA03.A00.A04();
                C53890Qi6.A02(pqh);
                listA01 = C53890Qi6.A01(pqh);
                qqy = QQY.A01;
            } finally {
            }
        }
        C52409Pmq c52409PmqA012 = A01("AES256_GCM");
        String strA0Z2 = AbstractC10760Rg.A0Z("android-keystore://", str2);
        if (!strA0Z2.startsWith("android-keystore://")) {
            throw AnonymousClass001.A0L("key URI must start with android-keystore://");
        }
        synchronized (obj) {
            try {
                try {
                    String string2 = applicationContext.getApplicationContext().getSharedPreferences(str, 0).getString("__androidx_security_crypto_encrypted_prefs_value_keyset__", null);
                    if (string2 == null) {
                        NL7 nl72 = new NL7();
                        try {
                            zA00 = NL7.A00(strA0Z2);
                        } catch (GeneralSecurityException | ProviderException e6) {
                            e = e6;
                        }
                        try {
                            o5cA012 = nl72.A01(strA0Z2);
                        } catch (GeneralSecurityException | ProviderException e7) {
                            e = e7;
                            if (!zA00) {
                                throw new KeyStoreException(String.format("the master key %s exists but is unusable", strA0Z2), e);
                            }
                            Log.w("AndroidKeysetManager", "cannot use Android Keystore, it'll be disabled", e);
                            c52846PuQA032 = A02(AbstractC54628REk.A0C(PQH.DEFAULT_INSTANCE));
                            c52846PuQA032.A02(c52409PmqA012);
                            c52846PuQA032.A01(((PQZ) AbstractC53823Qgm.A00(c52846PuQA032.A00().A01).keyInfo_.get(0)).keyId_);
                            AbstractC53645QUp.A00(o5cA012, c52846PuQA032.A00(), new C53449QHv(applicationContext, "__androidx_security_crypto_encrypted_prefs_value_keyset__", str));
                            new C53449QHv(applicationContext, "__androidx_security_crypto_encrypted_prefs_value_keyset__", str);
                            synchronized (c52846PuQA032) {
                            }
                        }
                        c52846PuQA032 = A02(AbstractC54628REk.A0C(PQH.DEFAULT_INSTANCE));
                        c52846PuQA032.A02(c52409PmqA012);
                        c52846PuQA032.A01(((PQZ) AbstractC53823Qgm.A00(c52846PuQA032.A00().A01).keyInfo_.get(0)).keyId_);
                        AbstractC53645QUp.A00(o5cA012, c52846PuQA032.A00(), new C53449QHv(applicationContext, "__androidx_security_crypto_encrypted_prefs_value_keyset__", str));
                    } else {
                        try {
                            byte[] bArrA014 = AbstractC53617QTc.A01(string2);
                            try {
                                O5C o5cA013 = new NL7().A01(strA0Z2);
                                try {
                                    ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(bArrA014);
                                    BinaryKeysetReader binaryKeysetReader2 = new BinaryKeysetReader();
                                    binaryKeysetReader2.A00 = byteArrayInputStream2;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    PQH pqh4 = C53890Qi6.A00(o5cA013, binaryKeysetReader2).A01;
                                    PPJ ppjA0C2 = AbstractC54628REk.A0C(pqh4);
                                    ppjA0C2.A06(pqh4);
                                    c52846PuQA032 = A02(ppjA0C2);
                                } catch (IOException | GeneralSecurityException e8) {
                                    e = e8;
                                    c52846PuQA032 = A03(bArrA014);
                                    new C53449QHv(applicationContext, "__androidx_security_crypto_encrypted_prefs_value_keyset__", str);
                                    synchronized (c52846PuQA032) {
                                    }
                                }
                            } catch (GeneralSecurityException | ProviderException e9) {
                                e = e9;
                                c52846PuQA032 = A03(bArrA014);
                                Log.w("AndroidKeysetManager", "cannot use Android Keystore, it'll be disabled", e);
                            }
                        } catch (IOException unused3) {
                            throw e;
                        }
                    }
                    new C53449QHv(applicationContext, "__androidx_security_crypto_encrypted_prefs_value_keyset__", str);
                } catch (ClassCastException | IllegalArgumentException unused4) {
                    throw new CharConversionException(String.format("can't read keyset; the pref value %s is not a valid hex string", "__androidx_security_crypto_encrypted_prefs_value_keyset__"));
                }
            } finally {
            }
        }
        synchronized (c52846PuQA032) {
            try {
                pqh2 = (PQH) c52846PuQA032.A00.A04();
                C53890Qi6.A02(pqh2);
                listA012 = C53890Qi6.A01(pqh2);
            } finally {
            }
        }
        PPE ppe = PPE.A00;
        Class clsA00 = ppe.A00(InterfaceC55834RqZ.class);
        if (clsA00 == null) {
            throw AbstractC44810L6p.A0w(AbstractC50864Ofz.A14(InterfaceC55834RqZ.class, "No wrapper found for "));
        }
        AbstractC53823Qgm.A01(pqh);
        C52684Prc c52684Prc = null;
        HashMap mapA0w = AnonymousClass001.A0w();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (int i = 0; i < listA01.size(); i++) {
            C51969PQe c51969PQe = (C51969PQe) pqh.key_.get(i);
            PjH pjHA0H = c51969PQe.A0H();
            PjH pjH = PjH.ENABLED;
            if (pjHA0H.equals(pjH)) {
                PoC poC = (PoC) listA01.get(i);
                if (poC == null) {
                    C51967PQc c51967PQc3 = c51969PQe.keyData_;
                    if (c51967PQc3 == null) {
                        c51967PQc3 = C51967PQc.DEFAULT_INSTANCE;
                    }
                    throw AbstractC44810L6p.A0w(AbstractC10760Rg.A0I(i, "Key parsing of key with index ", " and type_url ", c51967PQc3.typeUrl_, " failed, unable to get primitive"));
                }
                PlJ plJ = poC.A00;
                try {
                    Object objA00 = C53736Qa2.A01.A00(plJ, clsA00);
                    int i2 = c51969PQe.keyId_;
                    boolean zA1P = AnonymousClass001.A1P(i2, pqh.primaryKeyId_);
                    if (objA00 == null) {
                        throw AnonymousClass001.A0R("`fullPrimitive` must not be null");
                    }
                    if (c51969PQe.A0H() != pjH) {
                        throw AbstractC44810L6p.A0w("only ENABLED key is allowed");
                    }
                    int iOrdinal = AbstractC54628REk.A0B(c51969PQe).ordinal();
                    if (iOrdinal == 2 || iOrdinal == 4) {
                        byteBufferAllocate2 = ByteBuffer.allocate(5);
                        byteBufferAllocate2.put((byte) 0);
                    } else if (iOrdinal == 1) {
                        byteBufferAllocate2 = ByteBuffer.allocate(5);
                        byteBufferAllocate2.put((byte) 1);
                    } else {
                        if (iOrdinal != 3) {
                            throw AbstractC44810L6p.A0w("unknown output prefix type");
                        }
                        bArrA012 = QCE.A00;
                        QRP qrpA00 = QRP.A00(bArrA012);
                        PjH pjHA0H2 = c51969PQe.A0H();
                        PjK pjKA0B = AbstractC54628REk.A0B(c51969PQe);
                        int i3 = c51969PQe.keyId_;
                        c51967PQc2 = c51969PQe.keyData_;
                        if (c51967PQc2 == null) {
                            c51967PQc2 = C51967PQc.DEFAULT_INSTANCE;
                        }
                        String str3 = c51967PQc2.typeUrl_;
                        C52684Prc c52684Prc2 = new C52684Prc();
                        c52684Prc2.A05 = objA00;
                        c52684Prc2.A04 = qrpA00;
                        c52684Prc2.A02 = pjHA0H2;
                        c52684Prc2.A03 = pjKA0B;
                        c52684Prc2.A00 = i3;
                        c52684Prc2.A06 = str3;
                        c52684Prc2.A01 = plJ;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        collection2 = (Collection) mapA0w.put(qrpA00, Collections.unmodifiableList(ECG.A15(c52684Prc2)));
                        if (collection2 != null) {
                            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                            arrayListA0t2.addAll(collection2);
                            arrayListA0t2.add(c52684Prc2);
                            mapA0w.put(qrpA00, Collections.unmodifiableList(arrayListA0t2));
                        }
                        arrayListA0t.add(c52684Prc2);
                        if (!zA1P) {
                            continue;
                        } else {
                            if (c52684Prc != null) {
                                throw AnonymousClass001.A0P("you cannot set two primary primitives");
                            }
                            c52684Prc = c52684Prc2;
                        }
                    }
                    byteBufferAllocate2.putInt(i2);
                    bArrA012 = QRP.A00(byteBufferAllocate2.array()).A01();
                    QRP qrpA002 = QRP.A00(bArrA012);
                    PjH pjHA0H22 = c51969PQe.A0H();
                    PjK pjKA0B2 = AbstractC54628REk.A0B(c51969PQe);
                    int i32 = c51969PQe.keyId_;
                    c51967PQc2 = c51969PQe.keyData_;
                    if (c51967PQc2 == null) {
                    }
                    String str32 = c51967PQc2.typeUrl_;
                    C52684Prc c52684Prc22 = new C52684Prc();
                    c52684Prc22.A05 = objA00;
                    c52684Prc22.A04 = qrpA002;
                    c52684Prc22.A02 = pjHA0H22;
                    c52684Prc22.A03 = pjKA0B2;
                    c52684Prc22.A00 = i32;
                    c52684Prc22.A06 = str32;
                    c52684Prc22.A01 = plJ;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    collection2 = (Collection) mapA0w.put(qrpA002, Collections.unmodifiableList(ECG.A15(c52684Prc22)));
                    if (collection2 != null) {
                    }
                    arrayListA0t.add(c52684Prc22);
                    if (!zA1P) {
                    }
                } catch (GeneralSecurityException e10) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("Unable to get primitive ");
                    sbA0k.append(clsA00);
                    sbA0k.append(" for key of type ");
                    C51967PQc c51967PQc4 = c51969PQe.keyData_;
                    if (c51967PQc4 == null) {
                        c51967PQc4 = C51967PQc.DEFAULT_INSTANCE;
                    }
                    sbA0k.append(c51967PQc4.typeUrl_);
                    throw new GeneralSecurityException(AnonymousClass001.A0e(", see https://developers.google.com/tink/faq/registration_errors", sbA0k), e10);
                }
            }
        }
        C52658Pr6 c52658Pr6 = new C52658Pr6();
        c52658Pr6.A04 = mapA0w;
        c52658Pr6.A03 = arrayListA0t;
        c52658Pr6.A00 = c52684Prc;
        c52658Pr6.A02 = clsA00;
        c52658Pr6.A01 = qqy;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        InterfaceC55834RqZ interfaceC55834RqZ = (InterfaceC55834RqZ) ppe.A01(c52658Pr6, InterfaceC55834RqZ.class);
        Class clsA002 = ppe.A00(InterfaceC55833RqY.class);
        if (clsA002 == null) {
            throw AbstractC44810L6p.A0w(AbstractC50864Ofz.A14(InterfaceC55833RqY.class, "No wrapper found for "));
        }
        AbstractC53823Qgm.A01(pqh2);
        C52684Prc c52684Prc3 = null;
        HashMap mapA0w2 = AnonymousClass001.A0w();
        ArrayList arrayListA0t3 = AnonymousClass001.A0t();
        for (int i4 = 0; i4 < listA012.size(); i4++) {
            C51969PQe c51969PQe2 = (C51969PQe) pqh2.key_.get(i4);
            PjH pjHA0H3 = c51969PQe2.A0H();
            PjH pjH2 = PjH.ENABLED;
            if (pjHA0H3.equals(pjH2)) {
                PoC poC2 = (PoC) listA012.get(i4);
                if (poC2 == null) {
                    C51967PQc c51967PQc5 = c51969PQe2.keyData_;
                    if (c51967PQc5 == null) {
                        c51967PQc5 = C51967PQc.DEFAULT_INSTANCE;
                    }
                    throw AbstractC44810L6p.A0w(AbstractC10760Rg.A0I(i4, "Key parsing of key with index ", " and type_url ", c51967PQc5.typeUrl_, " failed, unable to get primitive"));
                }
                PlJ plJ2 = poC2.A00;
                try {
                    Object objA002 = C53736Qa2.A01.A00(plJ2, clsA002);
                    int i5 = c51969PQe2.keyId_;
                    boolean zA1P2 = AnonymousClass001.A1P(i5, pqh2.primaryKeyId_);
                    if (objA002 == null) {
                        throw AnonymousClass001.A0R("`fullPrimitive` must not be null");
                    }
                    if (c51969PQe2.A0H() != pjH2) {
                        throw AbstractC44810L6p.A0w("only ENABLED key is allowed");
                    }
                    int iOrdinal2 = AbstractC54628REk.A0B(c51969PQe2).ordinal();
                    if (iOrdinal2 == 2 || iOrdinal2 == 4) {
                        byteBufferAllocate = ByteBuffer.allocate(5);
                        byteBufferAllocate.put((byte) 0);
                    } else if (iOrdinal2 == 1) {
                        byteBufferAllocate = ByteBuffer.allocate(5);
                        byteBufferAllocate.put((byte) 1);
                    } else {
                        if (iOrdinal2 != 3) {
                            throw AbstractC44810L6p.A0w("unknown output prefix type");
                        }
                        bArrA01 = QCE.A00;
                        QRP qrpA003 = QRP.A00(bArrA01);
                        PjH pjHA0H4 = c51969PQe2.A0H();
                        PjK pjKA0B3 = AbstractC54628REk.A0B(c51969PQe2);
                        int i6 = c51969PQe2.keyId_;
                        c51967PQc = c51969PQe2.keyData_;
                        if (c51967PQc == null) {
                            c51967PQc = C51967PQc.DEFAULT_INSTANCE;
                        }
                        String str4 = c51967PQc.typeUrl_;
                        C52684Prc c52684Prc4 = new C52684Prc();
                        c52684Prc4.A05 = objA002;
                        c52684Prc4.A04 = qrpA003;
                        c52684Prc4.A02 = pjHA0H4;
                        c52684Prc4.A03 = pjKA0B3;
                        c52684Prc4.A00 = i6;
                        c52684Prc4.A06 = str4;
                        c52684Prc4.A01 = plJ2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        collection = (Collection) mapA0w2.put(qrpA003, Collections.unmodifiableList(ECG.A15(c52684Prc4)));
                        if (collection != null) {
                            ArrayList arrayListA0t4 = AnonymousClass001.A0t();
                            arrayListA0t4.addAll(collection);
                            arrayListA0t4.add(c52684Prc4);
                            mapA0w2.put(qrpA003, Collections.unmodifiableList(arrayListA0t4));
                        }
                        arrayListA0t3.add(c52684Prc4);
                        if (!zA1P2) {
                            continue;
                        } else {
                            if (c52684Prc3 != null) {
                                throw AnonymousClass001.A0P("you cannot set two primary primitives");
                            }
                            c52684Prc3 = c52684Prc4;
                        }
                    }
                    byteBufferAllocate.putInt(i5);
                    bArrA01 = QRP.A00(byteBufferAllocate.array()).A01();
                    QRP qrpA0032 = QRP.A00(bArrA01);
                    PjH pjHA0H42 = c51969PQe2.A0H();
                    PjK pjKA0B32 = AbstractC54628REk.A0B(c51969PQe2);
                    int i62 = c51969PQe2.keyId_;
                    c51967PQc = c51969PQe2.keyData_;
                    if (c51967PQc == null) {
                    }
                    String str42 = c51967PQc.typeUrl_;
                    C52684Prc c52684Prc42 = new C52684Prc();
                    c52684Prc42.A05 = objA002;
                    c52684Prc42.A04 = qrpA0032;
                    c52684Prc42.A02 = pjHA0H42;
                    c52684Prc42.A03 = pjKA0B32;
                    c52684Prc42.A00 = i62;
                    c52684Prc42.A06 = str42;
                    c52684Prc42.A01 = plJ2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    collection = (Collection) mapA0w2.put(qrpA0032, Collections.unmodifiableList(ECG.A15(c52684Prc42)));
                    if (collection != null) {
                    }
                    arrayListA0t3.add(c52684Prc42);
                    if (!zA1P2) {
                    }
                } catch (GeneralSecurityException e11) {
                    StringBuilder sbA0k2 = AnonymousClass001.A0k();
                    sbA0k2.append("Unable to get primitive ");
                    sbA0k2.append(clsA002);
                    sbA0k2.append(" for key of type ");
                    C51967PQc c51967PQc6 = c51969PQe2.keyData_;
                    if (c51967PQc6 == null) {
                        c51967PQc6 = C51967PQc.DEFAULT_INSTANCE;
                    }
                    sbA0k2.append(c51967PQc6.typeUrl_);
                    throw new GeneralSecurityException(AnonymousClass001.A0e(", see https://developers.google.com/tink/faq/registration_errors", sbA0k2), e11);
                }
            }
        }
        C52658Pr6 c52658Pr62 = new C52658Pr6();
        c52658Pr62.A04 = mapA0w2;
        c52658Pr62.A03 = arrayListA0t3;
        c52658Pr62.A00 = c52684Prc3;
        c52658Pr62.A02 = clsA002;
        c52658Pr62.A01 = qqy;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        InterfaceC55833RqY interfaceC55833RqY2 = (InterfaceC55833RqY) ppe.A01(c52658Pr62, InterfaceC55833RqY.class);
        SharedPreferences sharedPreferences = applicationContext.getSharedPreferences(str, 0);
        SharedPreferencesC54106QpJ sharedPreferencesC54106QpJ = new SharedPreferencesC54106QpJ();
        sharedPreferencesC54106QpJ.A03 = str;
        sharedPreferencesC54106QpJ.A00 = sharedPreferences;
        sharedPreferencesC54106QpJ.A01 = interfaceC55833RqY2;
        sharedPreferencesC54106QpJ.A02 = interfaceC55834RqZ;
        sharedPreferencesC54106QpJ.A04 = AbstractC50863Ofy.A16();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return sharedPreferencesC54106QpJ;
    }

    public static C52409Pmq A01(String name) {
        AbstractC52736PsU abstractC52736PsU;
        QYN qyn = QYN.A01;
        synchronized (qyn) {
            Map map = qyn.A00;
            if (!map.containsKey(name)) {
                throw AbstractC44810L6p.A0w(AbstractC10760Rg.A0k("Name ", name, " does not exist"));
            }
            abstractC52736PsU = (AbstractC52736PsU) map.get(name);
        }
        C52409Pmq c52409Pmq = new C52409Pmq();
        c52409Pmq.A00 = abstractC52736PsU;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c52409Pmq;
    }

    public static C52846PuQ A02(Object obj) {
        C52846PuQ c52846PuQ = new C52846PuQ();
        c52846PuQ.A00 = (C51956PPr) obj;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c52846PuQ;
    }

    public static C52846PuQ A03(byte[] serializedKeyset) throws IOException {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(serializedKeyset);
        try {
            PQH pqh = (PQH) PPK.A03(C53853QhN.A00(), PQH.DEFAULT_INSTANCE, byteArrayInputStream);
            byteArrayInputStream.close();
            C53890Qi6.A02(pqh);
            C53890Qi6.A01(pqh);
            PPJ ppjA0C = AbstractC54628REk.A0C(pqh);
            ppjA0C.A06(pqh);
            return A02(ppjA0C);
        } catch (Throwable th) {
            byteArrayInputStream.close();
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Object A04(String str) {
        String str2;
        String str3;
        if (A05(str)) {
            throw new SecurityException(AbstractC10760Rg.A0Z(str, " is a reserved key for the encryption keyset."));
        }
        if (str == null) {
            str = "__NULL__";
        }
        try {
            String strA06 = A06(str);
            String string = this.A00.getString(strA06, null);
            if (string == null) {
                return null;
            }
            byte[] bArrA01 = AbstractC53825Qgo.A01(string);
            InterfaceC55833RqY interfaceC55833RqY = this.A01;
            Charset charset = StandardCharsets.UTF_8;
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(interfaceC55833RqY.ANM(bArrA01, strA06.getBytes(charset)));
            byteBufferWrap.position(0);
            int i = byteBufferWrap.getInt();
            Integer num = i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? null : C0RG.A0j : C0RG.A0Y : C0RG.A0N : C0RG.A0C : C0RG.A01 : C0RG.A00;
            if (num == null) {
                throw new SecurityException(AbstractC10760Rg.A0V("Unknown type ID for encrypted pref value: ", i));
            }
            int iIntValue = num.intValue();
            switch (iIntValue) {
                case 0:
                    int i2 = byteBufferWrap.getInt();
                    ByteBuffer byteBufferSlice = byteBufferWrap.slice();
                    byteBufferWrap.limit(i2);
                    String string2 = charset.decode(byteBufferSlice).toString();
                    boolean zEquals = string2.equals("__NULL__");
                    str2 = string2;
                    if (zEquals) {
                        return null;
                    }
                    return str2;
                case 1:
                    C0SN c0sn = new C0SN();
                    while (byteBufferWrap.hasRemaining()) {
                        int i3 = byteBufferWrap.getInt();
                        ByteBuffer byteBufferSlice2 = byteBufferWrap.slice();
                        byteBufferSlice2.limit(i3);
                        AbstractC50864Ofz.A1U(byteBufferWrap, i3);
                        c0sn.add(charset.decode(byteBufferSlice2).toString());
                    }
                    int size = c0sn.size();
                    str2 = c0sn;
                    if (size == 1) {
                        boolean zEquals2 = "__NULL__".equals(c0sn.A02[0]);
                        str2 = c0sn;
                        if (zEquals2) {
                            return null;
                        }
                    }
                    return str2;
                case 2:
                    return Integer.valueOf(byteBufferWrap.getInt());
                case 3:
                    return Long.valueOf(byteBufferWrap.getLong());
                case 4:
                    return Float.valueOf(byteBufferWrap.getFloat());
                case 5:
                    return Boolean.valueOf(byteBufferWrap.get() != 0);
                default:
                    switch (iIntValue) {
                        case 1:
                            str3 = "STRING_SET";
                            break;
                        case 2:
                            str3 = "INT";
                            break;
                        case 3:
                            str3 = "LONG";
                            break;
                        case 4:
                            str3 = "FLOAT";
                            break;
                        case 5:
                            str3 = "BOOLEAN";
                            break;
                        default:
                            str3 = "STRING";
                            break;
                    }
                    throw new SecurityException(AbstractC10760Rg.A0Z("Unhandled type for encrypted pref value: ", str3));
            }
        } catch (GeneralSecurityException e) {
            throw new SecurityException(AbstractC10760Rg.A1C("Could not decrypt value. ", e), e);
        }
    }

    public static boolean A05(String str) {
        return "__androidx_security_crypto_encrypted_prefs_key_keyset__".equals(str) || "__androidx_security_crypto_encrypted_prefs_value_keyset__".equals(str);
    }

    public String A06(String str) {
        if (str == null) {
            str = "__NULL__";
        }
        try {
            return AbstractC53825Qgo.A00(this.A02.ARC(AbstractC50863Ofy.A1W(str), this.A03.getBytes()));
        } catch (GeneralSecurityException e) {
            throw new SecurityException(AbstractC10760Rg.A1C("Could not encrypt key. ", e), e);
        }
    }

    @Override // android.content.SharedPreferences
    public boolean contains(String str) {
        if (A05(str)) {
            throw new SecurityException(AbstractC10760Rg.A0Z(str, " is a reserved key for the encryption keyset."));
        }
        return this.A00.contains(A06(str));
    }

    @Override // android.content.SharedPreferences
    public SharedPreferences.Editor edit() {
        SharedPreferences.Editor editorEdit = this.A00.edit();
        QpI qpI = new QpI();
        qpI.A03 = AbstractC93744aC.A10();
        qpI.A01 = this;
        qpI.A00 = editorEdit;
        qpI.A02 = AbstractC50863Ofy.A16();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return qpI;
    }

    @Override // android.content.SharedPreferences
    public Map getAll() {
        HashMap mapA0w = AnonymousClass001.A0w();
        Iterator itA12 = AnonymousClass001.A12(this.A00.getAll());
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            if (!A05(AnonymousClass001.A0j(entryA13))) {
                try {
                    String str = new String(this.A02.ANN(AbstractC53825Qgo.A01(AnonymousClass001.A0j(entryA13)), this.A03.getBytes()), StandardCharsets.UTF_8);
                    if (str.equals("__NULL__")) {
                        str = null;
                    }
                    mapA0w.put(str, A04(str));
                } catch (GeneralSecurityException e) {
                    throw new SecurityException(AbstractC10760Rg.A1C("Could not decrypt key. ", e), e);
                }
            }
        }
        return mapA0w;
    }

    @Override // android.content.SharedPreferences
    public boolean getBoolean(String str, boolean z) {
        Object objA04 = A04(str);
        return (objA04 == null || !(objA04 instanceof Boolean)) ? z : AnonymousClass001.A1U(objA04);
    }

    @Override // android.content.SharedPreferences
    public float getFloat(String str, float f) {
        Object objA04 = A04(str);
        return (objA04 == null || !(objA04 instanceof Float)) ? f : C18N.A00(objA04);
    }

    @Override // android.content.SharedPreferences
    public int getInt(String str, int i) {
        Object objA04 = A04(str);
        return (objA04 == null || !(objA04 instanceof Integer)) ? i : AnonymousClass001.A01(objA04);
    }

    @Override // android.content.SharedPreferences
    public long getLong(String str, long j) {
        Object objA04 = A04(str);
        return (objA04 == null || !(objA04 instanceof Long)) ? j : AnonymousClass001.A07(objA04);
    }

    @Override // android.content.SharedPreferences
    public String getString(String str, String str2) {
        Object objA04 = A04(str);
        return (objA04 == null || !(objA04 instanceof String)) ? str2 : (String) objA04;
    }

    @Override // android.content.SharedPreferences
    public Set getStringSet(String str, Set set) {
        Object objA04 = A04(str);
        Set c0sn = objA04 instanceof Set ? (Set) objA04 : new C0SN();
        return c0sn.size() > 0 ? c0sn : set;
    }

    @Override // android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.A04.add(onSharedPreferenceChangeListener);
    }

    @Override // android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.A04.remove(onSharedPreferenceChangeListener);
    }
}
