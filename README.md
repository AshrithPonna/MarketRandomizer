# Project: Market Randomization
_A CS19300 project that shows terminal output, primarily regarding randomized stock information (with a goal of introducing clients to more "hidden" asset options)._
# Project Initialization
`Please note that additional Maven folders in the directory are expected for Maven compilation and build capabilities.`

To run the program, 
1. Please note that you **need Apache Maven, a dependency-based application.**
2. Once acquired, ensure that your mandatory 'pom.xml' file is the same as the one in this directory for all viable import dependencies.
3. In Maven, a Java dependency, run the following: 
```bash
mvn exec:java -Dexec.mainClass=MarketRandomizer
```
4. Follow the prompts to either loop or close the program.


## Project Relevance
The purpose of this project is to reduce the time spent looking for well-performing and lesser known stocks, comparative to the more well-known grouping(s). A more _diversified_ array list of assets can be visible here. This is an issue because when clients access a financial application, they only view well-known tickers instead of top-performing ones. 

## Project Scope (MVP)
There are several important criterion in the base model for prioritization:
* **Yahoo Finance (API)** referenced to access financial information and metrics.
* User is prompted for an input, which is linked to program functionality ("yes"/"no"); this is correlative to a **looped system**.
* Financial metrics are stored in an array list, which, in a **randomized** methodology, are visibly presented in groups of **3**.

## Flowchart Representation (Architecture)
`This is representative of the functionality and logistics behind this program; each identifier corresponds to a certain function of the program and how it relates to various inputs, outputs, libraries, etc.`

`For functionality, data is fetched from the yfinance4j library, serving as a gateway between Java and Yahoo Finance. From here, based on arbitrary valuations, and the addition of an ArrayList, indexed tickers are selected, and with the help of a client that requests information from Yahoo Finance, information on tickers are referenced. All taking place within a while loop, user input prompts the visibility of financial information attributed to these tickers, and with the addition of a scheduled graph-based feature, financial performance based on current price ($) market metrics are compared and shown via a link.`

<img width="956" height="567" alt="SystemDiagram" src="https://github.com/user-attachments/assets/0f4364b9-e5d0-4d98-841e-42b64a1de518" />

## Project Roadmap
`Components listed are finalized and in the works, do expect updates soon!`
- [x] API data requests and fetches, all based on an integrated client.
- [x] Conditional-based analyses, relative to Scanner-centric user inputs in Java.
- [x] Apache Maven dependency verifications, correlative to imported libraries.
- [x] Creating RestClient object to allow for API requests (manually modernized and identified, leading to built variant).
- [x] ArrayList indexing based on arbitrary values.
- [x] Requesting API based on common referenced object YFinance (and other subsidiaries like Ticker).
- [x] UI-based terminal output developed for output clarity.
- [x] Creating loop-based user-input selection, accounting for boundary cases like incorrect user inputs and exiting systems.
- [x] Changing padding and syntax behind terminal outputs for clarity.
- [x] (SCHEDULED) - Creating a chart.js encoded link for graph generation (via QuickChart API).
- [ ] (SCHEDULED) - Allowing users to change the number of financial assets on screen.
- [ ] (SCHEDULED) - Allowing users to specify what sectors or industries they'd like to have preference-based assets for.
- [ ] (SCHEDULED) - Allowing users to be able to view various different financial graph variations (possible independent tickers; individual metrics).
- [ ] (SCHEDULED) - UI improvements (potentially adding time, date, animation, or optimized effects to the terminal system). 


## Future Plans
`Every aspect listed are generalized ideas and are not limited to the ideas themselves.`
* Add a functionality element to the system that integrates another user prompt for the specific industry/sector.
* Add a graph that is representative of an asset's financial performance over time.
* Allow the user to prioritize shown assets, which are saved in a database, impacting future algorithm outputs.
* Showing extra financial details about assets (just being more in-depth about metrics in general).
* Incorporating the ability for users to change the number of stocks being presented randomly (i.e., count = 1 --> count = 5).

## Technical Stack
* Language(s): Java
* IDE(s): Visual Studio Code
* Library(s): Math, Java.io, BigDecimal, Scanner, List, ArrayList, RestClient, JdkClientHttpRequestFactory, yfinance4j (Ticker, YFinance)
* External Tool(s): Yahoo Finance (API), QuickChart (API), RestClient (Client) 
* Data Storage(s): ArrayLists, Lists, ints, Strings

## Project Demo
`Please click the link below to view a live YouTube demo of the application.`

**Link: **https://youtu.be/ewc8xadwYtY


_Last Updated: 11/28/2026 @ 5:30 P.M._
