package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.data.viewdata.threadsettings.magicwords.MagicWordsViewData;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.p116ui.emoji.model.Emoji;

/* loaded from: classes6.dex */
public final class DM8 implements EA9 {
    public final /* synthetic */ B53 A00;

    public DM8(B53 b53) {
        this.A00 = b53;
    }

    @Override // p000X.EA9
    public void C2i() {
        String str;
        B53 b53 = this.A00;
        C190488y4 c190488y4 = (C190488y4) C273418w.A0D(b53.A0B);
        FbUserSession fbUserSession = b53.A02;
        if (fbUserSession == null) {
            str = "fbUserSession";
        } else {
            MagicWordsViewData magicWordsViewData = b53.A04;
            if (magicWordsViewData != null) {
                Object value = magicWordsViewData.A06.getValue();
                if (value == null) {
                    throw AnonymousClass001.A0O();
                }
                ThreadKey threadKey = (ThreadKey) value;
                Bundle bundle = b53.mArguments;
                if (bundle == null) {
                    throw AnonymousClass001.A0O();
                }
                String string = bundle.getString("entry_point_key");
                C24750yX.A0G(threadKey, 1);
                C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c190488y4.A00), C18M.A00(1723));
                if (c62112rgA0A.isSampled()) {
                    B11 b11 = new B11();
                    b11.A07("id", C190488y4.A00(fbUserSession, threadKey));
                    AbstractC22362AkN.A1G(b11, threadKey);
                    c62112rgA0A.A7h(b11, "thread");
                    AbstractC93734aB.A1M(c62112rgA0A, string);
                    c62112rgA0A.Beo();
                    return;
                }
                return;
            }
            str = "magicWordsViewData";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.EA9
    public CPL CXR() {
        C23293B0z c23293B0z;
        B53 b53 = this.A00;
        MagicWordsViewData magicWordsViewData = b53.A04;
        String str = "magicWordsViewData";
        if (magicWordsViewData != null) {
            int i = magicWordsViewData.A00 == 0 ? 0 : -3;
            CPL cplA01 = magicWordsViewData.A01();
            if (cplA01 instanceof C1B) {
                C190488y4 c190488y4 = (C190488y4) C273418w.A0D(b53.A0B);
                FbUserSession fbUserSession = b53.A02;
                if (fbUserSession == null) {
                    str = "fbUserSession";
                } else {
                    Bundle bundle = b53.mArguments;
                    if (bundle == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    ThreadKey threadKeyA0T = AbstractC22355AkG.A0T(bundle);
                    Bundle bundle2 = b53.mArguments;
                    if (bundle2 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    String string = bundle2.getString("entry_point_key");
                    MagicWordsViewData magicWordsViewData2 = b53.A04;
                    if (magicWordsViewData2 != null) {
                        String strValueOf = String.valueOf(magicWordsViewData2.A0J);
                        MagicWordsViewData magicWordsViewData3 = b53.A04;
                        if (magicWordsViewData3 != null) {
                            Emoji emoji = magicWordsViewData3.A0I;
                            String strA00 = emoji != null ? emoji.A00() : null;
                            Integer numValueOf = Integer.valueOf(i);
                            C24750yX.A0G(strValueOf, 3);
                            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c190488y4.A00), C18M.A00(1720));
                            if (c62112rgA0A.isSampled()) {
                                if (threadKeyA0T != null) {
                                    c23293B0z = new C23293B0z();
                                    c23293B0z.A07("id", C190488y4.A00(fbUserSession, threadKeyA0T));
                                    AbstractC22362AkN.A1G(c23293B0z, threadKeyA0T);
                                } else {
                                    c23293B0z = null;
                                }
                                c62112rgA0A.A7f("magic_word", strValueOf);
                                c62112rgA0A.A7f("emoji", strA00);
                                c62112rgA0A.A7h(c23293B0z, "thread");
                                AbstractC93734aB.A1M(c62112rgA0A, string);
                                c62112rgA0A.A7f("magic_word_type", C190488y4.A01(numValueOf));
                                c62112rgA0A.Beo();
                            }
                            MagicWordsViewData magicWordsViewData4 = b53.A04;
                            if (magicWordsViewData4 != null) {
                                magicWordsViewData4.A0I = null;
                                magicWordsViewData4.A0J = null;
                                magicWordsViewData4.A0O = false;
                                magicWordsViewData4.A00 = 0;
                                B53.A03(b53);
                            }
                        }
                    }
                }
            }
            return cplA01;
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009a  */
    @Override // p000X.EA9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CZG(CharSequence charSequence) {
        MagicWordsViewData magicWordsViewData;
        int i;
        FbUserSession fbUserSession;
        B12 b12;
        B53 b53 = this.A00;
        MagicWordsViewData magicWordsViewData2 = b53.A04;
        String str = "magicWordsViewData";
        if (magicWordsViewData2 != null) {
            if (magicWordsViewData2.A0O || AbstractC18130li.A0Q(charSequence)) {
                magicWordsViewData = b53.A04;
                if (magicWordsViewData != null) {
                    magicWordsViewData.A0J = charSequence;
                    return;
                }
            } else {
                MagicWordsViewData magicWordsViewData3 = b53.A04;
                if (magicWordsViewData3 != null) {
                    int i2 = magicWordsViewData3.A00;
                    if (i2 == 0) {
                        magicWordsViewData3.A0O = true;
                        magicWordsViewData3.A00 = 0;
                        i = 0;
                        C190488y4 c190488y4 = (C190488y4) C273418w.A0D(b53.A0B);
                        fbUserSession = b53.A02;
                        if (fbUserSession == null) {
                            str = "fbUserSession";
                        } else {
                            Bundle bundle = b53.mArguments;
                            if (bundle == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            ThreadKey threadKeyA0T = AbstractC22355AkG.A0T(bundle);
                            Bundle bundle2 = b53.mArguments;
                            if (bundle2 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            String string = bundle2.getString("entry_point_key");
                            Integer numValueOf = Integer.valueOf(i);
                            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c190488y4.A00), C18M.A00(1725));
                            if (c62112rgA0A.isSampled()) {
                                if (threadKeyA0T != null) {
                                    b12 = new B12();
                                    b12.A07("id", C190488y4.A00(fbUserSession, threadKeyA0T));
                                    AbstractC22362AkN.A1G(b12, threadKeyA0T);
                                } else {
                                    b12 = null;
                                }
                                c62112rgA0A.A7h(b12, "thread");
                                AbstractC93734aB.A1M(c62112rgA0A, string);
                                c62112rgA0A.A7f("magic_word_type", C190488y4.A01(numValueOf));
                                c62112rgA0A.Beo();
                            }
                            magicWordsViewData = b53.A04;
                            if (magicWordsViewData != null) {
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            if (i2 != 2) {
                            }
                            C190488y4 c190488y42 = (C190488y4) C273418w.A0D(b53.A0B);
                            fbUserSession = b53.A02;
                            if (fbUserSession == null) {
                            }
                        } else {
                            magicWordsViewData3.A00 = 2;
                        }
                        i = -3;
                        C190488y4 c190488y422 = (C190488y4) C273418w.A0D(b53.A0B);
                        fbUserSession = b53.A02;
                        if (fbUserSession == null) {
                        }
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
