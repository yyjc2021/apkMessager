package p000X;

import android.util.Base64;
import com.facebook.wearable.airshield.security.PrivateKey;
import com.facebook.wearable.airshield.security.PublicKey;
import com.facebook.wearable.manifest.Manifest;
import com.meta.common.monad.railway.Result;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Jnl */
/* loaded from: classes8.dex */
public final class C41798Jnl {
    public static C41798Jnl A05;
    public static final Object A06 = AnonymousClass001.A0S();
    public C41713JmJ A00;
    public C41713JmJ A01;
    public C41601JkH A02;
    public C41905JrR A03;
    public C41905JrR A04;

    private final Result A00(byte[] bArr) {
        PublicKey publicKey;
        EnumC39846Ivr enumC39846Ivr;
        Result resultA01;
        EnumC39846Ivr enumC39846Ivr2;
        synchronized (A06) {
            try {
                C41905JrR c41905JrR = this.A04;
                synchronized (C41905JrR.A05) {
                    publicKey = (PublicKey) ((BTI) c41905JrR.A02.getValue()).A00;
                }
                if (publicKey == null) {
                    resultA01 = AbstractC42006Jte.A01(EnumC39846Ivr.A0F);
                } else {
                    Manifest manifest = new Manifest();
                    manifest.setup(publicKey.serialize());
                    EnumC39903Iwm enumC39903IwmLoadData = manifest.loadData(bArr);
                    JI0 ji0 = JI0.$redex_init_class;
                    switch (enumC39903IwmLoadData.ordinal()) {
                        case 0:
                            PrivateKey privateKeyA01 = A01();
                            if (privateKeyA01 == null) {
                                resultA01 = AbstractC42006Jte.A01(EnumC39846Ivr.A0E);
                                break;
                            } else {
                                switch (manifest.loadDevices(privateKeyA01, EnumC39888IwX.A03).ordinal()) {
                                    case 0:
                                        resultA01 = AbstractC42006Jte.A02(manifest);
                                        break;
                                    case 1:
                                        enumC39846Ivr2 = EnumC39846Ivr.A09;
                                        resultA01 = AbstractC42006Jte.A01(enumC39846Ivr2);
                                        break;
                                    case 2:
                                        enumC39846Ivr2 = EnumC39846Ivr.A0B;
                                        resultA01 = AbstractC42006Jte.A01(enumC39846Ivr2);
                                        break;
                                    case 3:
                                        enumC39846Ivr2 = EnumC39846Ivr.A0C;
                                        resultA01 = AbstractC42006Jte.A01(enumC39846Ivr2);
                                        break;
                                    case 4:
                                        enumC39846Ivr2 = EnumC39846Ivr.A0A;
                                        resultA01 = AbstractC42006Jte.A01(enumC39846Ivr2);
                                        break;
                                    case 5:
                                        enumC39846Ivr2 = EnumC39846Ivr.A08;
                                        resultA01 = AbstractC42006Jte.A01(enumC39846Ivr2);
                                        break;
                                    case 6:
                                        enumC39846Ivr2 = EnumC39846Ivr.A0D;
                                        resultA01 = AbstractC42006Jte.A01(enumC39846Ivr2);
                                        break;
                                    default:
                                        throw C18N.A16();
                                }
                            }
                        case 1:
                            enumC39846Ivr = EnumC39846Ivr.A03;
                            break;
                        case 2:
                            enumC39846Ivr = EnumC39846Ivr.A05;
                            break;
                        case 3:
                            enumC39846Ivr = EnumC39846Ivr.A06;
                            break;
                        case 4:
                            enumC39846Ivr = EnumC39846Ivr.A04;
                            break;
                        case 5:
                            enumC39846Ivr = EnumC39846Ivr.A02;
                            break;
                        case 6:
                            enumC39846Ivr = EnumC39846Ivr.A07;
                            break;
                        default:
                            throw C18N.A16();
                    }
                    resultA01 = AbstractC42006Jte.A01(enumC39846Ivr);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return resultA01;
    }

    public final PrivateKey A01() {
        PrivateKey privateKey;
        synchronized (A06) {
            C41713JmJ c41713JmJ = this.A00;
            synchronized (C41713JmJ.A04) {
                privateKey = (PrivateKey) ((C22571Anq) c41713JmJ.A01.getValue()).A00;
            }
        }
        return privateKey;
    }

    public final Result A02() {
        Result resultA00;
        synchronized (A06) {
            resultA00 = A00(A06());
        }
        return resultA00;
    }

    public final Result A03(byte[] bArr) {
        Result resultA02;
        C24750yX.A0G(bArr, 0);
        synchronized (A06) {
            resultA02 = A00(bArr).A02(new HVe(2, bArr, this));
        }
        return resultA02;
    }

    public final C42891KPq A04(Function1 function1) {
        C42891KPq c42891KPq;
        synchronized (A06) {
            C41905JrR c41905JrR = this.A04;
            C39705ItX.A00.mo0d("ManifestRecordStore", "Registering a manifest monitor");
            synchronized (C41905JrR.A05) {
                c41905JrR.A01.add(function1);
                function1.invoke((byte[]) ((BTI) c41905JrR.A02.getValue()).A01);
                c42891KPq = new C42891KPq(new HZE(16, c41905JrR, function1));
            }
        }
        return c42891KPq;
    }

    public final UUID A05(PublicKey publicKey) {
        UUID uuidRandomUUID;
        C24750yX.A0G(publicKey, 0);
        synchronized (A06) {
            C41601JkH c41601JkH = this.A02;
            synchronized (C41601JkH.A03) {
                String strA0c = AnonymousClass001.A0c(Base64.encodeToString(publicKey.serialize(), 2), (Map) c41601JkH.A01.getValue());
                if (strA0c != null) {
                    uuidRandomUUID = UUID.fromString(strA0c);
                    C24750yX.A0F(uuidRandomUUID);
                } else {
                    uuidRandomUUID = UUID.randomUUID();
                    C24750yX.A0F(uuidRandomUUID);
                    ((Map) c41601JkH.A01.getValue()).put(Base64.encodeToString(publicKey.serialize(), 2), uuidRandomUUID.toString());
                    C41601JkH.A00(c41601JkH);
                }
            }
        }
        return uuidRandomUUID;
    }

    public final byte[] A06() {
        byte[] bArr;
        synchronized (A06) {
            C41905JrR c41905JrR = this.A04;
            synchronized (C41905JrR.A05) {
                bArr = (byte[]) ((BTI) c41905JrR.A02.getValue()).A01;
            }
        }
        return bArr;
    }
}
