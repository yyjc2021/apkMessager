package com.facebook.messaging.model.threadkey;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.user.model.UserKey;
import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;
import java.util.Locale;
import p000X.AbstractC10760Rg;
import p000X.AbstractC50862Ofx;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C18N;
import p000X.C18O;
import p000X.C2M9;
import p000X.C61592qo;
import p000X.EnumC27841Bf;
import p000X.MDp;

/* loaded from: classes2.dex */
public final class ThreadKey implements Parcelable {
    public String A00;
    public final long A01;
    public final long A02;
    public final long A03;
    public final long A04;
    public final long A05;
    public final C2M9 A06;
    public final boolean A07;
    public static Long A0A = 0L;
    public static Long A08 = -10L;
    public static Long A0B = -12L;
    public static Long A09 = -14L;
    public static final Parcelable.Creator CREATOR = new C61592qo(35);

    /* JADX WARN: Removed duplicated region for block: B:122:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ThreadKey(C2M9 c2m9, long j, long j2, long j3, long j4, long j5, boolean z) {
        int i;
        this.A06 = c2m9;
        this.A04 = j;
        this.A02 = j2;
        this.A05 = j3;
        this.A03 = j4;
        this.A01 = j5;
        this.A07 = z;
        switch (c2m9.ordinal()) {
            case 0:
            case 26:
            case 28:
                if (j != -1) {
                    i = (j > (-16L) ? 1 : (j == (-16L) ? 0 : -1));
                    if (i == 0) {
                    }
                    Preconditions.checkArgument(false);
                    throw C0RU.createAndThrow();
                }
                if (j2 > -1 && j3 > -1) {
                    if (j4 == -1) {
                        if (j5 == -1) {
                            return;
                        }
                    }
                }
                Preconditions.checkArgument(false);
                throw C0RU.createAndThrow();
            case 1:
            case 8:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 23:
            case 24:
                if (j > -1) {
                }
                Preconditions.checkArgument(false);
                throw C0RU.createAndThrow();
            case 2:
            case 6:
                if (j2 == -1 && j3 == -1) {
                }
                Preconditions.checkArgument(false);
                throw C0RU.createAndThrow();
            case 3:
            case 10:
            case 11:
            default:
                throw AnonymousClass002.A05(c2m9, "Unsupported ThreadKey type: ", AnonymousClass001.A0k());
            case 4:
            case 5:
            case 7:
                Preconditions.checkArgument(AnonymousClass001.A1O((j > (-1L) ? 1 : (j == (-1L) ? 0 : -1))));
                Preconditions.checkArgument(AnonymousClass001.A1O((j2 > (-1L) ? 1 : (j2 == (-1L) ? 0 : -1))));
                Preconditions.checkArgument(AnonymousClass001.A1O((j3 > (-1L) ? 1 : (j3 == (-1L) ? 0 : -1))));
                if (j4 > -1) {
                }
                Preconditions.checkArgument(false);
                throw C0RU.createAndThrow();
            case 9:
                if (j < 1) {
                    if (j2 > -1) {
                        if (j4 == -1) {
                        }
                        break;
                    }
                }
                Preconditions.checkArgument(false);
                throw C0RU.createAndThrow();
            case 12:
            case 13:
            case 22:
            case 27:
                if (j2 == -1 && j3 == -1 && j4 == -1 && (z || j5 != -1)) {
                    return;
                }
                Preconditions.checkArgument(false);
                throw C0RU.createAndThrow();
            case 21:
                i = (j > (-1L) ? 1 : (j == (-1L) ? 0 : -1));
                if (i == 0) {
                }
                Preconditions.checkArgument(false);
                throw C0RU.createAndThrow();
            case 25:
                Preconditions.checkArgument(C18O.A1T((j2 > (-1L) ? 1 : (j2 == (-1L) ? 0 : -1))));
                if (j3 > -1) {
                    return;
                }
                Preconditions.checkArgument(false);
                throw C0RU.createAndThrow();
        }
    }

    public static int A00(C2M9 c2m9) {
        switch (c2m9.ordinal()) {
            case 0:
                return 1;
            case 1:
            case 4:
            case 5:
            case 7:
                return 2;
            case 2:
                return 6;
            case 3:
                return 7;
            case 6:
            case 8:
            case 10:
            case 11:
            default:
                throw AnonymousClass002.A05(c2m9, "Unsupported ThreadKey type: ", AnonymousClass001.A0k());
            case 9:
                return 13;
            case 12:
            case 14:
            case 22:
                return 15;
            case 13:
            case 15:
            case 27:
                return 16;
            case 16:
                return 18;
            case 17:
                return 27;
            case 18:
                return 154;
            case 19:
                return 152;
            case 20:
                return 26;
            case 21:
                return 201;
            case 23:
                return 5;
            case 24:
                return 202;
            case 25:
                return 203;
            case 26:
                return 204;
        }
    }

    @NeverInline
    public static ThreadKey A01(long j) {
        return new ThreadKey(C2M9.A01, -1L, -1L, -1L, -1L, j, false);
    }

    public static ThreadKey A02(long j) {
        return new ThreadKey(C2M9.A02, -1L, -1L, -1L, -1L, j, false);
    }

    @NeverInline
    public static ThreadKey A03(long j) {
        return A0P(C2M9.A0E, j);
    }

    public static ThreadKey A04(long j) {
        return A0P(C2M9.A08, j);
    }

    public static ThreadKey A05(long j) {
        return new ThreadKey(C2M9.A09, j, -1L, -1L, -1L, -1L, false);
    }

    public static ThreadKey A06(long j) {
        return A0P(C2M9.A0A, j);
    }

    public static ThreadKey A07(long j) {
        return new ThreadKey(C2M9.A05, j, -1L, -1L, -1L, -1L, false);
    }

    @NeverInline
    public static ThreadKey A08(long j) {
        return A0P(C2M9.A0S, j);
    }

    public static ThreadKey A09(long j) {
        return new ThreadKey(C2M9.A0C, j, -1L, -1L, -1L, -1L, false);
    }

    public static ThreadKey A0A(long j) {
        return new ThreadKey(C2M9.A0D, j, -1L, -1L, -1L, -1L, false);
    }

    @NeverInline
    public static ThreadKey A0B(long j) {
        return new ThreadKey(C2M9.A0F, -1L, -1L, -1L, -1L, j, false);
    }

    @NeverInline
    public static ThreadKey A0C(long j) {
        return new ThreadKey(C2M9.A0G, -1L, -1L, -1L, -1L, j, false);
    }

    @NeverInline
    public static ThreadKey A0D(long j) {
        return A0P(C2M9.A0H, j);
    }

    public static ThreadKey A0E(long j) {
        return new ThreadKey(C2M9.A0J, j, -1L, -1L, -1L, -1L, false);
    }

    public static ThreadKey A0F(long j) {
        return A0P(C2M9.A0K, j);
    }

    public static ThreadKey A0G(long j) {
        return A0P(C2M9.A0L, j);
    }

    @NeverInline
    public static ThreadKey A0H(long j) {
        return new ThreadKey(C2M9.A0N, -1L, -1L, -1L, j, -1L, false);
    }

    public static ThreadKey A0I(long j) {
        return new ThreadKey(C2M9.A0O, -1L, -1L, -1L, j, -1L, false);
    }

    @Deprecated
    public static ThreadKey A0J(long j, long j2) {
        return new ThreadKey(C2M9.A02, j2, -1L, -1L, -1L, j, false);
    }

    @NeverInline
    public static ThreadKey A0K(long j, long j2) {
        return new ThreadKey(C2M9.A03, -1L, j, j2, -1L, -1L, false);
    }

    @NeverInline
    public static ThreadKey A0L(long j, long j2) {
        return new ThreadKey(C2M9.A04, -1L, j, j2, -1L, -1L, false);
    }

    @Deprecated
    public static ThreadKey A0M(long j, long j2) {
        return new ThreadKey(C2M9.A0B, -j, j, j2, -1L, -1L, false);
    }

    public static ThreadKey A0N(long j, long j2) {
        return new ThreadKey(C2M9.A0M, -1L, j, j2, -1L, -1L, false);
    }

    @NeverInline
    public static ThreadKey A0O(long j, long j2) {
        return new ThreadKey(C2M9.A0Q, -1L, j, j2, -1L, -1L, false);
    }

    @NeverInline
    public static ThreadKey A0P(C2M9 c2m9, long j) {
        return new ThreadKey(c2m9, j, -1L, -1L, -1L, -1L, false);
    }

    public static ThreadKey A0Q(String str, boolean z) throws Exception {
        String[] strArrSplit;
        int length;
        ThreadKey threadKeyA0L;
        ThreadKey threadKey;
        if (str != null && (length = (strArrSplit = str.split(":")).length) >= 1) {
            try {
                C2M9 c2m9ValueOf = C2M9.valueOf(strArrSplit[0]);
                if (c2m9ValueOf == C2M9.A0M && length == 3) {
                    threadKeyA0L = A0N(C18N.A0C(strArrSplit, 1), C18N.A0C(strArrSplit, 2));
                } else if (c2m9ValueOf == C2M9.A0D && length == 2) {
                    threadKeyA0L = A0A(Long.parseLong(strArrSplit[1]));
                } else {
                    C2M9 c2m9 = C2M9.A0H;
                    if (c2m9ValueOf == c2m9 && length == 2) {
                        threadKeyA0L = A0P(c2m9, C18N.A0C(strArrSplit, 1));
                    } else if (c2m9ValueOf == C2M9.A0C && length == 2) {
                        threadKeyA0L = A09(C18N.A0C(strArrSplit, 1));
                    } else if (c2m9ValueOf == C2M9.A0J && length == 2) {
                        threadKeyA0L = A0E(C18N.A0C(strArrSplit, 1));
                    } else if (c2m9ValueOf == C2M9.A0N && length == 2) {
                        threadKeyA0L = A0H(C18N.A0C(strArrSplit, 1));
                    } else {
                        C2M9 c2m92 = C2M9.A0P;
                        if (c2m9ValueOf == c2m92 && length == 2) {
                            threadKey = new ThreadKey(c2m92, -1L, -1L, -1L, C18N.A0C(strArrSplit, 1), -1L, false);
                        } else if (c2m9ValueOf == C2M9.A0O && length == 2) {
                            threadKeyA0L = A0I(C18N.A0C(strArrSplit, 1));
                        } else if (c2m9ValueOf == C2M9.A0B) {
                            threadKeyA0L = A0M(C18N.A0C(strArrSplit, 1), length == 3 ? C18N.A0C(strArrSplit, 2) : 0L);
                        } else {
                            C2M9 c2m93 = C2M9.A01;
                            if (c2m9ValueOf == c2m93) {
                                if (length == 2) {
                                    threadKeyA0L = A01(C18N.A0C(strArrSplit, 1));
                                } else if (length == 3) {
                                    threadKey = new ThreadKey(c2m93, C18N.A0C(strArrSplit, 2), -1L, -1L, -1L, C18N.A0C(strArrSplit, 1), false);
                                }
                            }
                            if (c2m9ValueOf == C2M9.A02) {
                                if (length == 2) {
                                    threadKeyA0L = A02(Long.parseLong(strArrSplit[1]));
                                } else if (length == 3) {
                                    threadKeyA0L = A0J(C18N.A0C(strArrSplit, 1), C18N.A0C(strArrSplit, 2));
                                }
                            }
                            C2M9 c2m94 = C2M9.A0L;
                            if (c2m9ValueOf == c2m94 && length == 2) {
                                threadKeyA0L = A0P(c2m94, C18N.A0C(strArrSplit, 1));
                            } else {
                                C2M9 c2m95 = C2M9.A0K;
                                if (c2m9ValueOf == c2m95 && length == 2) {
                                    threadKeyA0L = A0P(c2m95, C18N.A0C(strArrSplit, 1));
                                } else if (c2m9ValueOf == C2M9.A09 && length == 2) {
                                    threadKeyA0L = A05(C18N.A0C(strArrSplit, 1));
                                } else {
                                    C2M9 c2m96 = C2M9.A08;
                                    if (c2m9ValueOf == c2m96 && length == 2) {
                                        threadKeyA0L = A0P(c2m96, C18N.A0C(strArrSplit, 1));
                                    } else {
                                        C2M9 c2m97 = C2M9.A0A;
                                        if (c2m9ValueOf == c2m97 && length == 2) {
                                            threadKeyA0L = A0P(c2m97, C18N.A0C(strArrSplit, 1));
                                        } else {
                                            C2M9 c2m98 = C2M9.A0S;
                                            if (c2m9ValueOf == c2m98 && length == 2) {
                                                threadKeyA0L = A0P(c2m98, C18N.A0C(strArrSplit, 1));
                                            } else if (c2m9ValueOf == C2M9.A05 && length == 2) {
                                                threadKeyA0L = A07(C18N.A0C(strArrSplit, 1));
                                            } else if (c2m9ValueOf == C2M9.A03 && length == 3) {
                                                threadKeyA0L = A0K(C18N.A0C(strArrSplit, 1), C18N.A0C(strArrSplit, 2));
                                            } else if (c2m9ValueOf == C2M9.A0G && length == 2) {
                                                threadKeyA0L = A0C(C18N.A0C(strArrSplit, 1));
                                            } else if (c2m9ValueOf == C2M9.A0F && length == 2) {
                                                threadKeyA0L = A0B(C18N.A0C(strArrSplit, 1));
                                            } else {
                                                C2M9 c2m99 = C2M9.A0E;
                                                if (c2m9ValueOf == c2m99 && length == 2) {
                                                    threadKeyA0L = A0P(c2m99, C18N.A0C(strArrSplit, 1));
                                                } else if (c2m9ValueOf == C2M9.A0Q && length == 3) {
                                                    threadKeyA0L = A0O(C18N.A0C(strArrSplit, 1), C18N.A0C(strArrSplit, 2));
                                                } else if (c2m9ValueOf == C2M9.A04 && length == 3) {
                                                    threadKeyA0L = A0L(C18N.A0C(strArrSplit, 1), C18N.A0C(strArrSplit, 2));
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        threadKeyA0L = threadKey;
                    }
                }
                threadKeyA0L.A00 = str;
                return threadKeyA0L;
            } catch (Exception e) {
                if (!z) {
                    throw e;
                }
            }
        }
        return null;
    }

    public static UserKey A0R(ThreadKey threadKey) {
        if (!A0q(threadKey)) {
            return null;
        }
        return new UserKey(EnumC27841Bf.FACEBOOK, Long.toString(threadKey.A02));
    }

    public static Integer A0S(ThreadKey threadKey) {
        return (threadKey == null || !(threadKey.A1H() || threadKey.A18())) ? C0RG.A00 : C0RG.A01;
    }

    @Deprecated
    public static String A0T(ThreadKey threadKey) {
        return Base64.encodeToString(AbstractC10760Rg.A0W("message_thread:", threadKey.A0w()).getBytes(), 11);
    }

    public static String A0U(ThreadKey threadKey) {
        C2M9 c2m9 = threadKey.A06;
        return c2m9.ordinal() != 3 ? c2m9.toString().toLowerCase(Locale.ROOT) : "encrypted_one_to_one";
    }

    public static boolean A0V(ThreadKey threadKey) {
        return threadKey != null && threadKey.A11();
    }

    public static boolean A0W(ThreadKey threadKey) {
        return threadKey != null && threadKey.A12();
    }

    public static boolean A0X(ThreadKey threadKey) {
        return threadKey != null && threadKey.A13();
    }

    public static boolean A0Y(ThreadKey threadKey) {
        return threadKey != null && threadKey.A15();
    }

    public static boolean A0Z(ThreadKey threadKey) {
        if (threadKey == null) {
            return false;
        }
        C2M9 c2m9 = threadKey.A06;
        return c2m9 == C2M9.A03 || c2m9 == C2M9.A0E;
    }

    public static boolean A0a(ThreadKey threadKey) {
        return threadKey != null && threadKey.A17();
    }

    public static boolean A0b(ThreadKey threadKey) {
        if (threadKey == null) {
            return false;
        }
        C2M9 c2m9 = threadKey.A06;
        return c2m9 == C2M9.A0S || c2m9 == C2M9.A05;
    }

    public static boolean A0c(ThreadKey threadKey) {
        if (threadKey != null) {
            return threadKey.A15() || threadKey.A1E() || threadKey.A1D();
        }
        return false;
    }

    public static boolean A0d(ThreadKey threadKey) {
        if (threadKey != null) {
            return threadKey.A11() || threadKey.A06 == C2M9.A0K || threadKey.A1N();
        }
        return false;
    }

    @NeverInline
    public static boolean A0e(ThreadKey threadKey) {
        return threadKey.A12() || threadKey.A06 == C2M9.A0L || threadKey.A1O();
    }

    public static boolean A0f(ThreadKey threadKey) {
        return threadKey != null && threadKey.A1D();
    }

    public static boolean A0g(ThreadKey threadKey) {
        if (threadKey == null) {
            return false;
        }
        C2M9 c2m9 = threadKey.A06;
        return c2m9 == C2M9.A0M || c2m9 == C2M9.A02 || c2m9 == C2M9.A0B || c2m9 == C2M9.A0L || c2m9 == C2M9.A0G || c2m9 == C2M9.A0Q;
    }

    public static boolean A0h(ThreadKey threadKey) {
        if (threadKey == null) {
            return false;
        }
        C2M9 c2m9 = threadKey.A06;
        return c2m9 == C2M9.A0D || c2m9 == C2M9.A0H || c2m9 == C2M9.A01 || c2m9 == C2M9.A0K || c2m9 == C2M9.A0N;
    }

    public static boolean A0i(ThreadKey threadKey) {
        return threadKey != null && threadKey.A1H();
    }

    public static boolean A0j(ThreadKey threadKey) {
        return threadKey != null && threadKey.A06 == C2M9.A0A;
    }

    @Deprecated
    public static boolean A0k(ThreadKey threadKey) {
        return threadKey != null && threadKey.A06 == C2M9.A0B;
    }

    public static boolean A0l(ThreadKey threadKey) {
        return threadKey != null && threadKey.A06 == C2M9.A05;
    }

    public static boolean A0m(ThreadKey threadKey) {
        return threadKey != null && threadKey.A06 == C2M9.A0D;
    }

    public static boolean A0n(ThreadKey threadKey) {
        return threadKey != null && threadKey.A1M();
    }

    public static boolean A0o(ThreadKey threadKey) {
        return threadKey != null && threadKey.A1P();
    }

    public static boolean A0p(ThreadKey threadKey) {
        return threadKey != null && threadKey.A1Q();
    }

    public static boolean A0q(ThreadKey threadKey) {
        return threadKey != null && threadKey.A06 == C2M9.A0M;
    }

    public static boolean A0r(ThreadKey threadKey) {
        return threadKey != null && threadKey.A1T();
    }

    public static boolean A0s(ThreadKey threadKey) {
        return threadKey != null && threadKey.A06 == C2M9.A0N;
    }

    public static boolean A0t(ThreadKey threadKey) {
        if (threadKey == null) {
            return false;
        }
        C2M9 c2m9 = threadKey.A06;
        return c2m9 == C2M9.A0P || c2m9 == C2M9.A0O;
    }

    @Deprecated
    public static boolean A0u(ThreadKey threadKey) {
        return threadKey != null && threadKey.A06 == C2M9.A0R;
    }

    @Deprecated
    public static boolean A0v(ThreadKey threadKey) {
        return threadKey != null && threadKey.A06 == C2M9.A0R;
    }

    public long A0w() {
        C2M9 c2m9 = this.A06;
        return (c2m9 == C2M9.A0M || c2m9 == C2M9.A0T || c2m9 == C2M9.A03 || c2m9 == C2M9.A0Q || c2m9 == C2M9.A04) ? this.A02 : this.A04;
    }

    public long A0x() {
        C2M9 c2m9 = this.A06;
        long jA0w = (c2m9 == C2M9.A02 || c2m9 == C2M9.A01 || c2m9 == C2M9.A0G || c2m9 == C2M9.A0F) ? this.A01 : (c2m9 == C2M9.A0N || c2m9 == C2M9.A0O || c2m9 == C2M9.A0P) ? this.A03 : A0w();
        boolean z = jA0w != -1;
        if (z) {
            return jA0w;
        }
        Preconditions.checkState(z, "msys threadKey cannot be -1");
        throw C0RU.createAndThrow();
    }

    public String A0y() {
        long jMax;
        StringBuilder sb;
        String str;
        int iOrdinal = this.A06.ordinal();
        if (iOrdinal == 0) {
            long j = this.A05;
            long j2 = this.A02;
            long jMin = Math.min(j, j2);
            jMax = Math.max(j, j2);
            sb = new StringBuilder();
            sb.append(jMin);
            sb.append("u");
        } else if (iOrdinal == 1) {
            sb = AnonymousClass001.A0k();
            str = "g";
            sb.append(str);
            jMax = this.A04;
        } else {
            if (iOrdinal == 2) {
                sb = AnonymousClass001.A0k();
                str = "f";
            } else if (iOrdinal == 6) {
                sb = AnonymousClass001.A0k();
                str = MDp.__redex_internal_original_name;
            } else if (iOrdinal != 8) {
                if (iOrdinal != 23) {
                    return XplatRemoteAsset.UNKNOWN;
                }
                sb = AnonymousClass001.A0k();
                str = "g";
            } else {
                sb = AnonymousClass001.A0k();
                str = "m";
            }
            sb.append(str);
            jMax = this.A04;
        }
        sb.append(jMax);
        return sb.toString();
    }

    public String A0z() {
        StringBuilder sbA0k;
        long j;
        C2M9 c2m9;
        String strName;
        String string = this.A00;
        if (string == null) {
            C2M9 c2m92 = this.A06;
            switch (c2m92.ordinal()) {
                case 0:
                case 21:
                case 25:
                case 26:
                    sbA0k = new StringBuilder();
                    strName = c2m92.name();
                    sbA0k.append(strName);
                    sbA0k.append(":");
                    sbA0k.append(this.A02);
                    sbA0k.append(":");
                    j = this.A05;
                    sbA0k.append(j);
                    string = sbA0k.toString();
                    break;
                case 1:
                case 2:
                case 6:
                case 8:
                case 14:
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                case 20:
                case 23:
                case 24:
                    sbA0k = new StringBuilder();
                    sbA0k.append(c2m92.name());
                    sbA0k.append(":");
                    j = this.A04;
                    sbA0k.append(j);
                    string = sbA0k.toString();
                    break;
                case 3:
                    sbA0k = AnonymousClass001.A0k();
                    c2m9 = C2M9.A0T;
                    strName = c2m9.name();
                    sbA0k.append(strName);
                    sbA0k.append(":");
                    sbA0k.append(this.A02);
                    sbA0k.append(":");
                    j = this.A05;
                    sbA0k.append(j);
                    string = sbA0k.toString();
                    break;
                case 4:
                case 5:
                case 7:
                    sbA0k = AnonymousClass001.A0k();
                    sbA0k.append(c2m92.name());
                    sbA0k.append(":");
                    j = this.A03;
                    sbA0k.append(j);
                    string = sbA0k.toString();
                    break;
                case 9:
                    sbA0k = AnonymousClass001.A0k();
                    c2m9 = C2M9.A0B;
                    strName = c2m9.name();
                    sbA0k.append(strName);
                    sbA0k.append(":");
                    sbA0k.append(this.A02);
                    sbA0k.append(":");
                    j = this.A05;
                    sbA0k.append(j);
                    string = sbA0k.toString();
                    break;
                case 10:
                case 11:
                default:
                    string = AbstractC50862Ofx.A00(173);
                    break;
                case 12:
                case 13:
                case 22:
                case 27:
                    sbA0k = new StringBuilder();
                    sbA0k.append(c2m92.name());
                    sbA0k.append(":");
                    j = this.A01;
                    sbA0k.append(j);
                    string = sbA0k.toString();
                    break;
            }
            this.A00 = string;
        }
        return string;
    }

    public String A10() {
        return String.valueOf(A0x());
    }

    public boolean A11() {
        return this.A06 == C2M9.A01;
    }

    public boolean A12() {
        return this.A06 == C2M9.A02;
    }

    public boolean A13() {
        return this.A06 == C2M9.A03;
    }

    public boolean A14() {
        return this.A06 == C2M9.A0E;
    }

    public boolean A15() {
        C2M9 c2m9 = this.A06;
        return c2m9 == C2M9.A01 || c2m9 == C2M9.A02;
    }

    public boolean A16() {
        C2M9 c2m9 = this.A06;
        return c2m9 == C2M9.A03 || c2m9 == C2M9.A0E;
    }

    public boolean A17() {
        C2M9 c2m9 = this.A06;
        return c2m9 == C2M9.A09 || c2m9 == C2M9.A08;
    }

    public boolean A18() {
        return this.A06 == C2M9.A0S || A1J();
    }

    public boolean A19() {
        return A1B() || A1A();
    }

    public boolean A1A() {
        return this.A06 == C2M9.A0K || A11() || A1N();
    }

    public boolean A1B() {
        return this.A06 == C2M9.A0L || A12() || A1O();
    }

    public boolean A1C() {
        C2M9 c2m9 = this.A06;
        return c2m9 == C2M9.A0D || c2m9 == C2M9.A0H || c2m9 == C2M9.A01 || c2m9 == C2M9.A0N || c2m9 == C2M9.A0K || c2m9 == C2M9.A0S || c2m9 == C2M9.A05 || c2m9 == C2M9.A0F;
    }

    public boolean A1D() {
        C2M9 c2m9 = this.A06;
        return c2m9 == C2M9.A0G || c2m9 == C2M9.A0F;
    }

    public boolean A1E() {
        C2M9 c2m9 = this.A06;
        return c2m9 == C2M9.A0L || c2m9 == C2M9.A0K;
    }

    public boolean A1F() {
        C2M9 c2m9 = this.A06;
        return c2m9 == C2M9.A0M || c2m9 == C2M9.A0Q || c2m9 == C2M9.A02 || c2m9 == C2M9.A0B || c2m9 == C2M9.A0L || c2m9 == C2M9.A0G || c2m9 == C2M9.A04;
    }

    public boolean A1G() {
        return this.A06 == C2M9.A04 || this.A04 == -16;
    }

    public boolean A1H() {
        return A17() || A1I();
    }

    public boolean A1I() {
        return this.A06 == C2M9.A0A;
    }

    public boolean A1J() {
        return this.A06 == C2M9.A05;
    }

    public boolean A1K() {
        return this.A06 == C2M9.A0C;
    }

    public boolean A1L() {
        return this.A06 == C2M9.A0D;
    }

    public boolean A1M() {
        C2M9 c2m9 = this.A06;
        return c2m9 == C2M9.A0D || c2m9 == C2M9.A0H || c2m9 == C2M9.A0P || c2m9 == C2M9.A0N || c2m9 == C2M9.A0S || c2m9 == C2M9.A05 || c2m9 == C2M9.A0E;
    }

    public boolean A1N() {
        return this.A06 == C2M9.A0F;
    }

    public boolean A1O() {
        return this.A06 == C2M9.A0G;
    }

    public boolean A1P() {
        return this.A06 == C2M9.A0H;
    }

    public boolean A1Q() {
        return this.A06 == C2M9.A0J;
    }

    public boolean A1R() {
        return this.A06 == C2M9.A0M || A1L();
    }

    public boolean A1S() {
        return A1T() || A1H() || A1M();
    }

    public boolean A1T() {
        C2M9 c2m9 = this.A06;
        return c2m9 == C2M9.A0M || c2m9 == C2M9.A0Q || A1L() || A1P() || A1U() || c2m9 == C2M9.A0S || A1J() || A1G();
    }

    public boolean A1U() {
        return this.A06 == C2M9.A0N;
    }

    public boolean A1V() {
        C2M9 c2m9 = this.A06;
        return c2m9 == C2M9.A0P || c2m9 == C2M9.A0O;
    }

    public boolean A1W() {
        return this.A06 == C2M9.A0M && this.A02 == this.A05;
    }

    @Deprecated
    public boolean A1X() {
        return (A1L() || A1Q() || this.A02 != this.A05) ? false : true;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                ThreadKey threadKey = (ThreadKey) obj;
                if (this.A06 != threadKey.A06 || this.A02 != threadKey.A02 || this.A04 != threadKey.A04 || this.A05 != threadKey.A05 || this.A03 != threadKey.A03 || this.A01 != threadKey.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iHashCode = this.A06.hashCode() * 31;
        long j = this.A04;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.A02;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.A05;
        int i3 = (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.A03;
        int i4 = (i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.A01;
        return i4 + ((int) (j5 ^ (j5 >>> 32)));
    }

    public String toString() {
        return A0z();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A06.name());
        parcel.writeLong(this.A04);
        parcel.writeLong(this.A02);
        parcel.writeLong(this.A05);
        parcel.writeLong(this.A03);
        parcel.writeLong(this.A01);
        parcel.writeByte(this.A07 ? (byte) 1 : (byte) 0);
    }
}
