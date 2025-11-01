package p000X;

import android.content.Context;
import com.facebook.graphservice.interfaces.Tree;
import com.facebook.graphservice.tree.TreeBuilderJNI;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicksilver.common.sharing.GameAsyncShareExtras;
import com.facebook.quicksilver.common.sharing.GameEntityShareExtras;
import com.facebook.quicksilver.common.sharing.GameShareExtras;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class G7n {
    public final Context A00 = C18N.A0D();

    public final C6GM A00(GameShareExtras gameShareExtras) {
        String str;
        String str2;
        String str3;
        C6GL c6gl;
        String str4;
        if (gameShareExtras.A00() == C0RG.A0C) {
            GameEntityShareExtras gameEntityShareExtras = (GameEntityShareExtras) gameShareExtras;
            str = ((GameShareExtras) gameEntityShareExtras).A01;
            str2 = ((GameShareExtras) gameEntityShareExtras).A02;
            str3 = gameEntityShareExtras.A02;
            str4 = gameEntityShareExtras.A01;
            c6gl = C6GL.A0S;
        } else {
            GameAsyncShareExtras gameAsyncShareExtras = (GameAsyncShareExtras) gameShareExtras;
            str = ((GameShareExtras) gameAsyncShareExtras).A01;
            str2 = gameAsyncShareExtras.A06;
            str3 = gameAsyncShareExtras.A04;
            c6gl = C6GL.A08;
            str4 = "";
        }
        Object obj = HTY.A01;
        C7BM c7bm = (C7BM) C58482jf.A00().newTreeBuilder("MessengerCallToAction", C64Z.class, 423528630);
        c7bm.A00(EnumC121905oY.A01, "action_open_type");
        c7bm.setString("native_url", AbstractC10760Rg.A0Z("fb-messenger://instant_games/play?game_id=", str));
        c7bm.A00(EnumC121915oZ.NORMAL, "cta_render_style");
        c7bm.setString("action_title", this.A00.getResources().getString(2132023006));
        ImmutableList immutableListM411of = ImmutableList.m411of((Object) c7bm.getResult(C121885oW.class, 423528630));
        TreeBuilderJNI treeBuilderJNIA0T = ECF.A0T(C58482jf.A00(), C64Z.class, "Image", 1583864102);
        treeBuilderJNIA0T.setString(TraceFieldType.Uri, str4);
        Tree result = treeBuilderJNIA0T.getResult(C58462jc.class, 1583864102);
        TreeBuilderJNI treeBuilderJNIA0T2 = ECF.A0T(C58482jf.A00(), C64Z.class, "Application", 774234602);
        treeBuilderJNIA0T2.setTree("app_center_cover_image", result);
        Tree result2 = treeBuilderJNIA0T2.getResult(C58462jc.class, 774234602);
        TreeBuilderJNI treeBuilderJNIA0T3 = ECF.A0T(C58482jf.A00(), C64Z.class, "MessengerRetailItem", 1203327745);
        treeBuilderJNIA0T3.setString("id", str);
        treeBuilderJNIA0T3.setString("name", str2);
        treeBuilderJNIA0T3.setString(AbstractC165597oP.A00(96), str3);
        treeBuilderJNIA0T3.setTree("application", result2);
        Tree result3 = treeBuilderJNIA0T3.getResult(I8I.class, 1203327745);
        TreeBuilderJNI treeBuilderJNIA0T4 = ECF.A0T(C58482jf.A00(), C64Z.class, "MessengerBusinessMessageItemsConnection", -149289062);
        treeBuilderJNIA0T4.setTreeList("nodes", (Iterable) ImmutableList.m411of((Object) result3));
        Tree result4 = treeBuilderJNIA0T4.getResult(C58462jc.class, -149289062);
        C64Z c64zA01 = I8V.A01("MessengerBusinessMessage");
        c64zA01.setString("id", str);
        c64zA01.setString("name", str2);
        c64zA01.setTreeList("call_to_actions", (Iterable) immutableListM411of);
        c64zA01.setTree("business_items", result4);
        Tree result5 = c64zA01.getResult(I8V.class, 2050259240);
        C64Z c64zA00 = C118265hN.A00();
        c64zA00.setTree("target", result5);
        c64zA00.A05(ImmutableList.m412of((Object) c6gl, (Object) C6GL.A0C), "style_list");
        C118265hN c118265hNA03 = c64zA00.A03();
        C64Z c64zA002 = C6GM.A00();
        c64zA002.setTree("story_attachment", (Tree) c118265hNA03);
        C6GM c6gmA04 = c64zA002.A04();
        C24750yX.A0C(c6gmA04);
        return c6gmA04;
    }
}
