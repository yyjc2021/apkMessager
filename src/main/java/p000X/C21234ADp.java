package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.sharedimage.SharedMedia;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import java.util.Map;

/* renamed from: X.ADp */
/* loaded from: classes5.dex */
public final class C21234ADp implements InterfaceC22113Afv {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C208179uU A01;

    public C21234ADp(FbUserSession fbUserSession, C208179uU c208179uU) {
        this.A01 = c208179uU;
        this.A00 = fbUserSession;
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x009a  */
    @Override // p000X.InterfaceC22113Afv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void ATW(C209129wr c209129wr) {
        C5VO c5vo;
        C4GG it;
        C209129wr c209129wr2;
        C208959wS c208959wS;
        if (c209129wr == null) {
            C208179uU.A00(this.A01);
            return;
        }
        C208179uU c208179uU = this.A01;
        String str = c208179uU.A07;
        int iHashCode = str.hashCode();
        if (iHashCode != 2157948) {
            if (iHashCode != 81665115) {
                if (iHashCode == 1436379622 && str.equals(AbstractC22351AkC.A00(43))) {
                    c209129wr2 = c209129wr.A00(C5VO.A04).A00(C5VO.A0A);
                }
            } else if (str.equals("VIDEO")) {
                c5vo = C5VO.A0I;
                ImmutableList.Builder builder = ImmutableList.builder();
                it = c209129wr.A01.iterator();
                while (it.hasNext()) {
                    SharedMedia sharedMedia = (SharedMedia) it.next();
                    if (sharedMedia.A03.A0R == c5vo) {
                        builder.add((Object) sharedMedia);
                    }
                }
                c209129wr2 = new C209129wr(c209129wr, builder.build());
            }
            c209129wr2 = c209129wr.A00(C5VO.A04);
        } else {
            if (str.equals("FILE")) {
                c5vo = C5VO.A0A;
                ImmutableList.Builder builder2 = ImmutableList.builder();
                it = c209129wr.A01.iterator();
                while (it.hasNext()) {
                }
                c209129wr2 = new C209129wr(c209129wr, builder2.build());
            }
            c209129wr2 = c209129wr.A00(C5VO.A04);
        }
        Map map = c208179uU.A09;
        String str2 = c208179uU.A07;
        ImmutableCollection immutableCollection = (ImmutableCollection) map.get(str2);
        ImmutableList immutableList = c209129wr2.A01;
        ImmutableList.Builder builder3 = ImmutableList.builder();
        builder3.addAll(immutableCollection);
        builder3.addAll(immutableList);
        map.put(str2, C1C4.A01(builder3));
        c208179uU.A08.put(c208179uU.A07, c209129wr2.A04 ? c209129wr2.A02 : null);
        ImmutableList immutableList2 = (ImmutableList) map.get(c208179uU.A07);
        if (immutableList2 != null && (c208959wS = c208179uU.A04) != null) {
            c208959wS.A00(immutableList2);
        }
        immutableList.size();
        c208179uU.A0A = false;
    }

    @Override // p000X.InterfaceC22113Afv
    public void ATZ(Throwable th) {
        C24750yX.A0G(th, 0);
        C18960nH.A0H("ThreadSettingSharedMediaLoader", "fetching group media history failed", th);
        C208179uU.A00(this.A01);
    }
}
