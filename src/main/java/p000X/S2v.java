package p000X;

import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class S2v extends Handler {
    public WeakReference A00;

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        TFL tfl;
        C40798JSx c40798JSx;
        C59564TsT[] c59564TsTArr;
        int length;
        int i;
        C40798JSx c40798JSx2;
        C24750yX.A0G(message, 0);
        if (message.what == 322420958 && (tfl = (TFL) this.A00.get()) != null && tfl.A0E) {
            try {
                C40798JSx c40798JSx3 = tfl.A09;
                if (c40798JSx3 == null || (length = (c59564TsTArr = c40798JSx3.A00).length) == 0 || (i = tfl.A00) >= length || i < 0) {
                    return;
                }
                C59564TsT c59564TsT = c59564TsTArr[i];
                U8P u8p = tfl.A07;
                C24750yX.A0F(u8p);
                int iAhk = u8p.Ahk();
                U8Q u8q = tfl.A08;
                float f = 1.0f;
                if (u8q != null && tfl.A06.A00) {
                    C24750yX.A0F(u8q);
                    float fAhn = u8q.Ahn();
                    if (fAhn > 0.0f) {
                        f = fAhn;
                    }
                }
                int i2 = iAhk + 10;
                int i3 = c59564TsT.A01;
                Integer num = i2 < i3 ? C0RG.A00 : iAhk > c59564TsT.A00 + 10 ? C0RG.A0C : C0RG.A01;
                if (num == C0RG.A01) {
                    long j = c59564TsT.A00 - i3;
                    if (tfl.A06.A00) {
                        j = (long) (j / f);
                    }
                    C59245Tko c59245Tko = tfl.A0A;
                    C24750yX.A0F(c59245Tko);
                    String str = c59564TsT.A02;
                    C24750yX.A0G(str, 1);
                    TC6 tc6 = new TC6();
                    tc6.A01 = str;
                    tc6.A00 = j;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c59245Tko.A00.A0J(tc6);
                    tfl.A00++;
                } else if (num != C0RG.A00) {
                    int i4 = tfl.A00;
                    C40798JSx c40798JSx4 = tfl.A09;
                    if (i4 >= 0) {
                        C24750yX.A0F(c40798JSx4);
                        int length2 = c40798JSx4.A00.length;
                        while (true) {
                            if (i4 >= length2) {
                                i4 = -1;
                                break;
                            }
                            C40798JSx c40798JSx5 = tfl.A09;
                            C24750yX.A0F(c40798JSx5);
                            if (c40798JSx5.A00[i4].A01 >= iAhk) {
                                break;
                            } else {
                                i4++;
                            }
                        }
                    } else {
                        i4 = -1;
                        if (c40798JSx4 != null) {
                            C59564TsT[] c59564TsTArr2 = c40798JSx4.A00;
                            int iBinarySearch = Arrays.binarySearch(c59564TsTArr2, 0, c59564TsTArr2.length, new C59564TsT(iAhk, iAhk, ""));
                            if (iBinarySearch < 0) {
                                iBinarySearch = -(iBinarySearch + 1);
                            }
                            C40798JSx c40798JSx6 = tfl.A09;
                            C24750yX.A0F(c40798JSx6);
                            if (iBinarySearch < c40798JSx6.A00.length) {
                                C40798JSx c40798JSx7 = tfl.A09;
                                C24750yX.A0F(c40798JSx7);
                                if (c40798JSx7.A00[iBinarySearch].A01 < iAhk) {
                                    iBinarySearch++;
                                }
                                C40798JSx c40798JSx8 = tfl.A09;
                                C24750yX.A0F(c40798JSx8);
                                if (iBinarySearch < c40798JSx8.A00.length) {
                                    i4 = iBinarySearch;
                                }
                            }
                        }
                    }
                    tfl.A00 = i4;
                    if (i4 < 0) {
                        return;
                    }
                } else if (tfl.A0C) {
                    return;
                }
                int i5 = tfl.A00;
                if (i5 < 0 || (c40798JSx2 = tfl.A09) == null) {
                    return;
                }
                C59564TsT[] c59564TsTArr3 = c40798JSx2.A00;
                if (i5 < c59564TsTArr3.length) {
                    long j2 = c59564TsTArr3[i5].A01 - iAhk;
                    if (tfl.A06.A00) {
                        j2 = (long) (j2 / f);
                    }
                    if (j2 > 0) {
                        Handler handler = tfl.A01;
                        C24750yX.A0F(handler);
                        Message messageObtainMessage = handler.obtainMessage(322420958);
                        C24750yX.A0C(messageObtainMessage);
                        Handler handler2 = tfl.A01;
                        C24750yX.A0F(handler2);
                        handler2.sendMessageDelayed(messageObtainMessage, j2);
                    }
                }
            } catch (RuntimeException e) {
                if (tfl.A0B || (c40798JSx = tfl.A09) == null) {
                    return;
                }
                tfl.A0B = true;
                tfl.A05.A0r(EnumC51000OiK.A1N, EnumC51121OkR.A08, c40798JSx.A02, AnonymousClass001.A0Z(e, "CustomSubtitleAdapter has encountered an error: ", AnonymousClass001.A0k()));
            }
        }
    }
}
