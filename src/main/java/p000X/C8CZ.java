package p000X;

import android.content.Context;
import android.content.pm.PackageManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.OdexSchemeArtXdex;
import com.facebook.inject.FbInjector;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.mapbox.mapboxsdk.style.layers.Property;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.8CZ */
/* loaded from: classes5.dex */
public final class C8CZ extends C90R implements InterfaceC22331Ajs {
    public final C0M4 A00;
    public final C0M4 A01;
    public final Context A02;

    public C8CZ(InterfaceC56103Rvt interfaceC56103Rvt) {
        super.A00 = interfaceC56103Rvt;
        this.A02 = FbInjector.A00();
        this.A00 = C271818c.A00(65635);
        this.A01 = C271818c.A00(131141);
    }

    private boolean A00() {
        return this.A01.get() == C02P.A0D;
    }

    @Override // p000X.C90R, p000X.InterfaceC22331Ajs
    public int Agb(int i) {
        long j;
        long j2;
        String str;
        switch (i) {
            case 1004:
                j = 36873883374387437L;
                j2 = 10;
                str = "audioBufferMultiplier";
                break;
            case 1005:
            default:
                return super.Agb(i);
            case 1006:
                j = 36873883374715121L;
                j2 = 2000;
                str = "surface_video_encoder_operation_timeout_ms";
                break;
            case 1007:
                j = 36873883374649584L;
                j2 = 4000;
                str = "avmuxer_wait_for_first_samples_timeouot_ms";
                break;
            case 1008:
                j = 36873883374584047L;
                j2 = 2000;
                str = "audio_recording_track_stop_timeout_ms";
                break;
            case 1009:
                j = 36873883374452974L;
                j2 = OdexSchemeArtXdex.STATE_DEX2OAT_CLASSPATH_SET;
                str = "buffer_size_in_samples";
                break;
            case 1010:
                j = 36873883374321900L;
                j2 = 0;
                str = Property.ICON_TEXT_FIT_WIDTH;
                break;
            case 1011:
                j = 36873883374321900L;
                j2 = 0;
                str = Property.ICON_TEXT_FIT_HEIGHT;
                break;
        }
        C49082Ek c49082Ek = (C49082Ek) this.A00.get();
        return (int) C49082Ek.A00(c49082Ek.A00.A00(j), null, c49082Ek).A02(str, j2);
    }

    @Override // p000X.C90R, p000X.InterfaceC22331Ajs
    public long AoS(int i) {
        long j;
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A00(), 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        if (i == 4) {
            j = 36594405557471429L;
        } else if (i == 5) {
            j = 36594405557536966L;
        } else if (i == 6) {
            j = 36592760584799306L;
        } else if (i == 7) {
            j = 36592760584864843L;
        } else {
            if (i == 16) {
                return 0L;
            }
            if (i != 22) {
                return super.AoS(i);
            }
            j = 36598563085750863L;
        }
        return C18N.A0B(interfaceC90164IoA08, j);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:187:? A[RETURN, SYNTHETIC] */
    @Override // p000X.C90R, p000X.InterfaceC22331Ajs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean BXU(int i) {
        long j;
        boolean zEquals;
        Object obj;
        C02P c02p;
        long j2;
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A00(), 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        C4A5 c4a5A03 = C1CO.A03();
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        if (i != 65) {
            if (i == 69) {
                if (!A00() && this.A01.get() == C02P.A0Q) {
                    j = 36311874019856455L;
                }
                return false;
            }
            try {
                if (i != 104) {
                    if (i != 111) {
                        if (i != 116) {
                            if (i != 123) {
                                if (i == 145) {
                                    j = 36317088108982289L;
                                } else {
                                    if (i == 147) {
                                        return true;
                                    }
                                    if (i != 172) {
                                        if (i != 174 && i != 101 && i != 102) {
                                            switch (i) {
                                                case 75:
                                                case 84:
                                                case 86:
                                                    return true;
                                                case 76:
                                                    j = 36314064451870780L;
                                                    break;
                                                case 77:
                                                    if (!A00()) {
                                                        obj = this.A01.get();
                                                        c02p = C02P.A0Q;
                                                        break;
                                                    } else {
                                                        return true;
                                                    }
                                                case 78:
                                                    j = 36312226205930103L;
                                                    break;
                                                case 79:
                                                    if (!((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(36312977825142988L)) {
                                                        j2 = 36312973530175691L;
                                                        zEquals = ((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(j2);
                                                        break;
                                                    } else {
                                                        return true;
                                                    }
                                                case 80:
                                                case 81:
                                                case 82:
                                                case 83:
                                                case 87:
                                                    break;
                                                case 85:
                                                    j = 36314803186180941L;
                                                    break;
                                                case 88:
                                                case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                                                case 91:
                                                case 92:
                                                    break;
                                                case 89:
                                                    j = 36314064451936317L;
                                                    break;
                                                case 93:
                                                    j = 2342154273346948054L;
                                                    break;
                                                default:
                                                    switch (i) {
                                                        case 95:
                                                        case 96:
                                                            zEquals = A00();
                                                            break;
                                                        case 97:
                                                            j = 36311285608025066L;
                                                            break;
                                                        case 98:
                                                            PackageManager packageManager = this.A02.getPackageManager();
                                                            if (packageManager != null) {
                                                                return packageManager.hasSystemFeature("org.chromium.arc.device_management");
                                                            }
                                                            break;
                                                        case 99:
                                                            return true;
                                                        default:
                                                            return super.BXU(i);
                                                    }
                                            }
                                        }
                                        return A00();
                                    }
                                    if (A00()) {
                                        j2 = 36320468248052111L;
                                        zEquals = ((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(j2);
                                    }
                                }
                            } else if (this.A01.get() == C02P.A0D) {
                                QSt qSt = QWL.A02;
                                Object objAfr = super.A00.Afr(qSt);
                                if (objAfr == null) {
                                    throw AnonymousClass002.A05(qSt, AbstractC50862Ofx.A00(54), AnonymousClass001.A0k());
                                }
                                if (((String) objAfr).equals("inspiration_reels")) {
                                    MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) c4a5A03;
                                    if (mobileConfigUnsafeContext.Ac4(72339073309736975L)) {
                                        zEquals = mobileConfigUnsafeContext.Ac4(72339073309802512L);
                                    }
                                }
                            }
                        } else if (A00()) {
                            j2 = 36312737322964659L;
                            zEquals = ((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(j2);
                        }
                        if (!zEquals) {
                            return true;
                        }
                    } else {
                        obj = this.A01.get();
                        c02p = C02P.A0d;
                    }
                    if (obj == c02p) {
                        return true;
                    }
                } else if (A00()) {
                    zEquals = ((InterfaceC56158Rwx) super.A00.AfK(InterfaceC56158Rwx.A00)).B7f().equals("inspiration_media_composition_player");
                    if (!zEquals) {
                    }
                }
            } catch (RuntimeException unused) {
            }
            return false;
        }
        j = 2342165285643045676L;
        return ((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(j);
    }

    @NeverInline
    @Deprecated
    public C8CZ() {
        Context contextA00;
        if (FbInjector.A02 == null) {
            contextA00 = FbInjector.A00();
        } else {
            contextA00 = FbInjector.A02;
        }
        this.A02 = contextA00;
        this.A00 = new C271818c(65635);
        this.A01 = new C271818c(131141);
    }
}
