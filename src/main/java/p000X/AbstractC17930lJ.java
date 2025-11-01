package p000X;

import android.util.Pair;
import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.common.dextricks.Constants;

/* renamed from: X.0lJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC17930lJ {
    public static final int[] A01 = {4096};
    public static C17920lI A00 = new C17920lI();

    /* JADX WARN: Removed duplicated region for block: B:16:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Pair A00(String str) {
        int i;
        int i2;
        int i3;
        boolean z;
        byte b;
        String[] strArr = {null};
        int[] iArr = A01;
        byte[] bArr = new byte[384];
        int iA00 = C17920lI.A00(A00, str, bArr);
        if (iA00 < 0) {
            i3 = 4;
        } else {
            int i4 = 0;
            int i5 = iArr[0];
            if ((i5 & 512) != 0) {
                i4 = 1;
                byte b2 = (char) (i5 & 255);
                if (i4 < iA00) {
                    i3 = 5;
                } else {
                    if ((i5 & 512) != 0) {
                        i = i4;
                        while (i < iA00 && bArr[i] != 41) {
                            i++;
                        }
                    } else {
                        i = i4;
                        if ((i5 & 1024) == 0) {
                            i = -1;
                            i2 = i4;
                            while (i2 < iA00 && bArr[i2] != b2) {
                                i2++;
                            }
                            if (i < 0) {
                                i = i2;
                            }
                            if (i2 < iA00) {
                                if ((i5 & 256) != 0) {
                                    for (int i6 = i2 + 1; i6 < iA00 && bArr[i6] == b2; i6++) {
                                    }
                                }
                            }
                            if ((i5 & 28672) != 0) {
                                if (i < 384) {
                                    z = true;
                                    b = bArr[i];
                                    bArr[i] = 0;
                                } else {
                                    z = false;
                                    b = 0;
                                }
                                if ((i5 & 4096) != 0) {
                                    int i7 = i4;
                                    while (true) {
                                        if (bArr[i7] == 0) {
                                            break;
                                        }
                                        i7++;
                                        if (i7 >= 384) {
                                            i7 = 384;
                                            break;
                                        }
                                    }
                                    strArr[0] = new String(bArr, i4, i7 - i4);
                                }
                                if (z) {
                                    bArr[i] = b;
                                }
                            }
                            i3 = 0;
                        } else {
                            while (bArr[i] != 34 && i < iA00) {
                                i++;
                            }
                        }
                    }
                    i2 = i + 1;
                    while (i2 < iA00) {
                        i2++;
                    }
                    if (i < 0) {
                    }
                    if (i2 < iA00) {
                    }
                    if ((i5 & 28672) != 0) {
                    }
                    i3 = 0;
                }
            } else {
                if ((i5 & 1024) != 0) {
                    if (bArr[0] != 34) {
                        i5 &= -1025;
                    }
                }
                byte b22 = (char) (i5 & 255);
                if (i4 < iA00) {
                }
            }
        }
        return new Pair(strArr[0], Integer.valueOf(i3));
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00aa A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A01(String str, int[] iArr, long[] jArr) {
        int i;
        int i2;
        boolean z;
        byte b;
        byte[] bArr = new byte[384];
        int iA00 = C17920lI.A00(A00, str, bArr);
        if (iA00 < 0) {
            return false;
        }
        int length = iArr.length;
        int length2 = jArr.length;
        int iMax = Math.max(0, Math.max(length2, 0));
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i4 < length) {
            int i6 = iArr[i4];
            if ((i6 & 512) != 0) {
                i3++;
            } else if ((i6 & 1024) != 0) {
                if (bArr[i3] != 34) {
                    i6 &= -1025;
                }
            }
            byte b2 = (char) (i6 & 255);
            if (i3 >= iA00) {
                return false;
            }
            if ((i6 & 512) != 0) {
                i = i3;
                while (i < iA00 && bArr[i] != 41) {
                    i++;
                }
            } else {
                i = i3;
                if ((i6 & 1024) == 0) {
                    i = -1;
                    i2 = i3;
                    while (i2 < iA00 && bArr[i2] != b2) {
                        i2++;
                    }
                    if (i < 0) {
                        i = i2;
                    }
                    if (i2 < iA00) {
                        i2++;
                        if ((i6 & 256) != 0) {
                            while (i2 < iA00 && bArr[i2] == b2) {
                                i2++;
                            }
                        }
                    }
                    if ((i6 & 28672) != 0) {
                        if (i < 384) {
                            z = true;
                            b = bArr[i];
                            bArr[i] = 0;
                        } else {
                            z = false;
                            b = 0;
                        }
                        if ((i6 & Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED) != 0 && i5 < length2) {
                            jArr[i5] = (i6 & EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH) != 0 ? bArr[i3] : AbstractC17910lH.A00(bArr, i3);
                        }
                        if (z) {
                            bArr[i] = b;
                        }
                        i5++;
                        if (i5 >= iMax) {
                            return true;
                        }
                    }
                    i4++;
                    i3 = i2;
                } else {
                    while (bArr[i] != 34 && i < iA00) {
                        i++;
                    }
                }
            }
            i2 = i + 1;
            while (i2 < iA00) {
                i2++;
            }
            if (i < 0) {
            }
            if (i2 < iA00) {
            }
            if ((i6 & 28672) != 0) {
            }
            i4++;
            i3 = i2;
        }
        return true;
    }

    public static boolean A02(String str, long[] jArr, String[] strArr) {
        return A00.A01(str, jArr, strArr, 0L);
    }
}
